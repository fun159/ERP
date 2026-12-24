package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigDto;
import cn.weiyisoft.platform.domain.sys.dto.config.ConfigKeyConst;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.domain.sys.service.ConfigService;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import cn.weiyisoft.platform.wechat.WechatMaApi;
import com.google.common.collect.ImmutableMap;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Service
public class WechatSubMsgService {


    @Autowired
    private WechatMaApi wechatMaApi;

    @Autowired
    private ConfigService configService;


    @Autowired
    private UserService userService;

    @Autowired
    private TaskDoneService taskDoneService;

    public void sendTodoMsg(Long tenantId, TaskTodo taskTodo) {

        try {

            ConfigDto configDto = this.configService.findByConfigKeyAndTenant(ConfigKeyConst.MA_CONF, tenantId);
            if (Objects.isNull(configDto) || Objects.isNull(configDto.getMaConfigDto())) {
                throw new BusException("请配置小程序相关参数信息");
            }


            sendTodoMsg(taskTodo, configDto.getMaConfigDto().getAppId());
        } catch (Exception e) {
            log.error("推送消息失败", e);
        }

    }

    private void sendTodoMsg(TaskTodo taskTodo, String appId) {
        User user = this.userService.findById(taskTodo.getUserId());
        if (Objects.isNull(user)) {
            throw new BusException("用户不存在");
        }

        if (Objects.nonNull(user.getOpenId())) {


            List<TaskDone> taskDoneList = this.taskDoneService.findByOrderSn(taskTodo.getOrderSn());

            Long applyUserId = CollectionUtils.isNotEmpty(taskDoneList) ? taskDoneList.get(0).getUserId() : taskTodo.getUserId();
            User applier = this.userService.findById(applyUserId);


            Map<String, String> parameters = ImmutableMap.of("number1", taskTodo.getOrderSn(), "thing2", taskTodo.getProcessInstanceName(), "date3", DateUtil.now(), "thing5", StringUtils.trim(taskTodo.getTaskName()), "name7", applier.getUserName());

            this.wechatMaApi.sendSubMsg(appId, user.getOpenId(), "", "pages/wait/main", parameters);

        }
    }


}
