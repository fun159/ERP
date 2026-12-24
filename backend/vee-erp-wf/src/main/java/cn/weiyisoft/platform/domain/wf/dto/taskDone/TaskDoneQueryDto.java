package cn.weiyisoft.platform.domain.wf.dto.taskDone;

import cn.weiyisoft.platform.domain.wf.entity.TaskDone;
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

/**
* @author lai
* @date 2020-04-08
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class TaskDoneQueryDto implements Serializable {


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

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "页面连接")
    private String url;

    @ApiModelProperty(value = "订单号")
    private String orderSn;



    /**
    * 实体转dto
    *
    * @return
    */
    public TaskDone convertTo() {
        return  new TaskDoneQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param taskDone
    * @return
    */
    public static TaskDoneQueryDto convertFrom(TaskDone taskDone) {

        TaskDoneQueryDto taskDoneQueryDto = new TaskDoneQueryDtoConvert().reverse().convert(taskDone);

        return taskDoneQueryDto;

    }


    private static class TaskDoneQueryDtoConvert extends  Converter<TaskDoneQueryDto, TaskDone> {


        @Override
        protected TaskDone doForward(TaskDoneQueryDto taskDoneQueryDto) {
            TaskDone taskDone = new TaskDone();
            BeanUtils.copyProperties(taskDoneQueryDto, taskDone);
            return taskDone;
        }

        @Override
        protected TaskDoneQueryDto doBackward(TaskDone taskDone) {
            TaskDoneQueryDto taskDoneQueryDto = new TaskDoneQueryDto();
            BeanUtils.copyProperties(taskDone, taskDoneQueryDto);
            return taskDoneQueryDto;
        }
    }
}