package cn.weiyisoft.platform.domain.wms.dto.purchaseOrder;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PaymentReqDto {

    @NotNull(message = "采购单id不允许为空")
    @ApiModelProperty(value = "采购单id", required = true)
    private Long purchaseOrderId;


    @NotNull(message = "本次付款金额不允许为空")
    @ApiModelProperty(value = "本次付款金额", required = true)
    private BigDecimal payAmount;


    @NotNull(message = "本次付款账号不允许为空")
    @ApiModelProperty(value = "付款账号", required = true)
    private Long accountId;


    @NotNull(message = "付款时间不允许为空")
    @ApiModelProperty(value = "付款时间(yyyy-MM-dd HH:mm:ss)", required = true)
    private Timestamp payTime;

    @ApiModelProperty(value = "备注", required = true)
    private String remark;
}
