package cn.weiyisoft.platform.domain.wf.dto.taskTodo;

import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-04-08
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class TaskTodoEditDto implements Serializable {
    @ApiModelProperty(value = "待办id")
    private Long id;

    @ApiModelProperty(value = "用户id")
    private Long userId;

    @ApiModelProperty(value = "流程实例id")
    private String processInstanceId;

    @ApiModelProperty(value = "任务id")
    private String taskInstanceId;

    @ApiModelProperty(value = "流程名称")
    private String processInstanceName;

    @ApiModelProperty(value = "到达时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp arriveTime;

    @ApiModelProperty(value = "接收时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp receiveTime;

    @ApiModelProperty(value = "处理时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp handleTime;

    @ApiModelProperty(value = "是否已接收")
    private Integer isReceived;

    @ApiModelProperty(value = "审批意见")
    private String approvalComment;

    @ApiModelProperty(value = "是否同意")
    private Integer isAgreed;

    @ApiModelProperty(value = "页面连接")
    private String url;


    /**
    * 实体转dto
    *
    * @return
    */
    public TaskTodo convertTo() {
        return  new TaskTodoEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param taskTodo
    * @return
    */
    public static TaskTodoEditDto convertFrom(TaskTodo taskTodo) {

        TaskTodoEditDto taskTodoEditDto = new TaskTodoEditDtoConvert().reverse().convert(taskTodo);

        return taskTodoEditDto;

    }


    private static class TaskTodoEditDtoConvert extends  Converter<TaskTodoEditDto, TaskTodo> {


        @Override
        protected TaskTodo doForward(TaskTodoEditDto taskTodoEditDto) {
            TaskTodo taskTodo = new TaskTodo();
            BeanUtils.copyProperties(taskTodoEditDto, taskTodo);
            return taskTodo;
        }

        @Override
        protected TaskTodoEditDto doBackward(TaskTodo taskTodo) {
            TaskTodoEditDto taskTodoEditDto = new TaskTodoEditDto();
            BeanUtils.copyProperties(taskTodo, taskTodoEditDto);
            return taskTodoEditDto;
        }
    }
}