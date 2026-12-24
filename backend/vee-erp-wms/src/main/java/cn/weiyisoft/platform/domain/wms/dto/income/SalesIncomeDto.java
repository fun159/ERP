package cn.weiyisoft.platform.domain.wms.dto.income;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SalesIncomeDto {


    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "销售员id")
    private Long userId;

    @ApiModelProperty(value = "销售员姓名")
    private String userName;

    @ApiModelProperty(value = "销售时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

    @ApiModelProperty(value = "客户id")
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "收款状态（0：未收款，1：已收款）")
    private Integer paymentStatus;

    @ApiModelProperty(value = "订单总额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;




    @ApiModelProperty(value = "收入金额")
    private BigDecimal occurAmount;

    @ApiModelProperty(value = "收入时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp receiveOccurTime;
}
