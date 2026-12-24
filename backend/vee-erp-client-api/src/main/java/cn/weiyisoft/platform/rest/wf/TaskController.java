package cn.weiyisoft.platform.rest.wf;

import cn.weiyisoft.platform.aop.security.IgnoreAuth;
import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.aop.security.SessionHolder;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.sys.dto.RoleDto;
import cn.weiyisoft.platform.domain.sys.entity.User;
import cn.weiyisoft.platform.domain.sys.service.UserService;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoDto;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;
import java.util.Map;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-04-08
*/
@Slf4j
@Validated
@RestController
@RequestMapping("api/task")
@Api(value = "TaskController", tags = "TaskController", description = "待办已办模块")
public class TaskController {

    @Autowired
    private TaskTodoService taskTodoService;

    @Autowired
    private TaskDoneService taskDoneService;


    @Autowired
    private UserService userService;


    @IgnoreAuth
    @GetMapping(value = "/createOrUpdateTaskTodo")
    @ApiOperation("创建或更新待办")
    public Result<String> createOrUpdateTaskTodo(
            @ApiParam(name="taskId", value = "任务实例id", required = true) @RequestParam @NotBlank(message = "任务id不允许为空") String taskId,
            @ApiParam(name="taskName", value = "任务名称", required = true) @RequestParam @NotBlank(message = "任务名称不允许为空") String taskName,
            @ApiParam(name="processInstanceId", value = "流程实例id", required = true) @RequestParam @NotBlank(message = "流程实例id不允许为空") String processInstanceId,
            @ApiParam(name="processInstanceName", value = "流程实例名称", required = true) @RequestParam @NotBlank(message = "流程实例名称不允许为空") String processInstanceName,
            @ApiParam(name="userId", value = "用户id", required = false) @RequestParam(required = false) Long userId,
            @ApiParam(name="orderSn", value = "订单号", required = false) @RequestParam(required = false) String orderSn,
            @ApiParam(name="url", value = "url", required = false) @RequestParam(required = false) String url,
            @ApiParam(name="tenantId", value = "租户id", required = true) @RequestParam @NotNull(message = "租户id") Long tenantId

            ){

        TaskTodo taskTodo = this.taskTodoService.findByTaskInstanceId(taskId);



        if (Objects.isNull(taskTodo)) {
            // 创建
            taskTodo = new TaskTodo();

            taskTodo.setUserId(userId);
            taskTodo.setTaskName(taskName);
            taskTodo.setProcessInstanceId(processInstanceId);
            taskTodo.setTaskInstanceId(taskId);
            taskTodo.setProcessInstanceName(processInstanceName);
            taskTodo.setArriveTime(MyDateUtil.currentTimestamp());
            taskTodo.setOrderSn(orderSn);
            taskTodo.setUrl(url);
            if (Objects.nonNull(userId)) {
                taskTodo.setReceiveTime(MyDateUtil.currentTimestamp());
                taskTodo.setIsReceived(YesOrNo.YES.getYesOrNoInt());

            }
            taskTodo.setTenantId(tenantId);

            this.taskTodoService.save(taskTodo);


        } else {
            // 更新
            taskTodo.setTaskName(taskName);
            taskTodo.setProcessInstanceId(processInstanceId);
            taskTodo.setProcessInstanceName(processInstanceName);
//            taskTodo.setOrderSn(orderSn);
//            taskTodo.setUrl(url);
//            taskTodo.setApprovalComment();

            if (Objects.isNull(taskTodo.getArriveTime())) {
                taskTodo.setArriveTime(MyDateUtil.currentTimestamp());
            }
            if (Objects.nonNull(userId)) {
                taskTodo.setReceiveTime(MyDateUtil.currentTimestamp());
                taskTodo.setIsReceived(YesOrNo.YES.getYesOrNoInt());
            }
//            taskTodo.setIsAgreed();
            taskTodo.setTaskInstanceId(taskId);
//            taskTodo.setOrderSn();

            this.taskTodoService.update(taskTodo);
        }





        return R.success();

    }


    @IgnoreAuth
    @GetMapping(value = "/completeTask")
    @ApiOperation("完成待办")
    public Result<String> completeTask(
            @ApiParam(name="taskId", value = "任务实例id", required = true) @RequestParam @NotBlank(message = "任务id不允许为空") String taskId,
            @ApiParam(name="approvalComment", value = "审批意见", required = false) @RequestParam(required = false) String approvalComment,
            @ApiParam(name="approval", value = "是否同意（0：不同意，其它：同意）", required = true) @RequestParam(required = false) Integer approval,
            @ApiParam(name="userId", value = "用户账号", required = false) @RequestParam(required = false) Long userId

    ){

        TaskTodo taskTodo = this.taskTodoService.findByTaskInstanceId(taskId);

        if (Objects.nonNull(taskTodo)) {
            if (Objects.isNull(taskTodo.getUserId())) {
                taskTodo.setUserId(userId);
            }


            taskTodoService.todoConvertToDone(approvalComment, Objects.nonNull(approval) ? approval : YesOrNo.YES.getYesOrNoInt(), taskTodo);

            this.taskTodoService.deleteById(taskTodo.getId());
        }

        return R.success();

    }




}