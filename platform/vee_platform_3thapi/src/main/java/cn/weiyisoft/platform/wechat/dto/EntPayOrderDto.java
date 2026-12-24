package cn.weiyisoft.platform.wechat.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class EntPayOrderDto {


    @ApiModelProperty(value = "订单号")
    private String orderSn;


    @ApiModelProperty(value = "收款人openId")
    private String openId;


    @ApiModelProperty(value = "支付金额(分)")
    private Integer amount;


    @ApiModelProperty(value = "描述")
    private String remark;

    @ApiModelProperty(value = "ip")
    private String ip;

}
