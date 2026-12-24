package cn.weiyisoft.platform.domain.wf.dto.taskDone;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import java.sql.Timestamp;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ApprovalCommentDto {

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

    @ApiModelProperty(value = "orderSn")
    private String orderSn;

    @ApiModelProperty(value = "用户账号")
    private String userName;

    @ApiModelProperty(value = "用户姓名")
    private String realName;

    @ApiModelProperty(value = "是否为待办（1：是，0：已办）")
    private Integer isTodo;

    @ApiModelProperty(value = "节点名称")
    private String taskName;



}
