package cn.weiyisoft.platform.domain.wf.service;

import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.ApprovalCommentDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoQueryDto;
import cn.weiyisoft.platform.domain.wf.dao.TaskTodoMapper;
import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import cn.weiyisoft.platform.base.util.ParameterUtil;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
* @author lai
* @date 2020-04-08
*/
@Slf4j
@Service
@Transactional
public class TaskTodoService extends AbstractService<TaskTodo> {
    @Autowired
    private TaskTodoMapper taskTodoMapper;

    @Autowired
    private TaskDoneService taskDoneService;

    @Transactional(readOnly = true)
    public List<TaskTodoDto> list(TaskTodoQueryDto taskTodoQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        return this.taskTodoMapper.list(taskTodoQueryDto);
    }

    @Transactional(readOnly = true)
    public List<TaskTodoDto> list(TaskTodoQueryDto taskTodoQueryDto) {
        return this.taskTodoMapper.list(taskTodoQueryDto);
    }

    @Transactional(readOnly = true)
    public TaskTodoDto taskTodoInfo(Long id) {
        TaskTodo taskTodo = this.findById(id);
        return TaskTodoDto.convertFrom(taskTodo);
    }

    public TaskTodo findByOrderSn(String orderSn, Long userId) {
        return this.taskTodoMapper.findByOrderSn(orderSn, userId);
    }

    public void deleteAllTodoByOrderSn(String orderSn) {

        this.taskTodoMapper.deleteAllTodo(orderSn);
    }

    public void todoConvertToDone(String approvalComment, Integer isAgreed, TaskTodo taskTodo) {
        if (Objects.nonNull(taskTodo)) {
            TaskDone taskDone = new TaskDone();

            BeanUtils.copyProperties(taskTodo, taskDone);
            taskDone.setId(null);
            taskDone.setHandleTime(MyDateUtil.currentTimestamp());
            taskDone.setIsAgreed(isAgreed);
            taskDone.setIsReceived(YesOrNo.YES.getYesOrNoInt());
            taskDone.setApprovalComment(approvalComment);
            taskDone.setReceiveTime(MyDateUtil.currentTimestamp());
            this.taskDoneService.save(taskDone);
        }
    }

    public List<ApprovalCommentDto> findByOrderSnList(List<String> allOrderSns) {
        return this.taskTodoMapper.findByOrderSnList(allOrderSns);
    }

    public TaskTodo findByTaskInstanceId(String taskInstanceId) {


        List<TaskTodoDto> list = this.list(TaskTodoQueryDto.builder().taskInstanceId(taskInstanceId).build());

        if (CollectionUtils.isNotEmpty(list)) {
            return list.get(0).convertTo();
        }


        return null;

    }
}