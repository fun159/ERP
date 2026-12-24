package cn.weiyisoft.platform.domain.wms.dto.salesOrder;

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
public class IncomeReqDto {

    @NotNull(message = "销售单id不允许为空")
    @ApiModelProperty(value = "销售单id", required = true)
    private Long salesOrderId;


    @NotNull(message = "本次收款金额不允许为空")
    @ApiModelProperty(value = "本次收款金额", required = true)
    private BigDecimal payAmount;


    @NotNull(message = "本次收款账号不允许为空")
    @ApiModelProperty(value = "收款账号", required = true)
    private Long accountId;


    @NotNull(message = "收款时间不允许为空")
    @ApiModelProperty(value = "收款时间(yyyy-MM-dd HH:mm:ss)", required = true)
    private Timestamp payTime;

    @ApiModelProperty(value = "备注", required = true)
    private String remark;
}
