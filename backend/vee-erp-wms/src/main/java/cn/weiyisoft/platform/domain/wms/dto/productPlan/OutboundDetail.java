package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Digits;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;


/**
* @author lhs
* @date 2020-12-16
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class OutboundDetail implements Serializable {

    @NotNull(message = "生产计划原材料id不允许为空")
    @ApiModelProperty(value = "生产计划原材料id", required = true)
    private Long productPlanMaterialId;

    @Min(value = 0, message = "出库数量不允许小于0")
    @NotNull(message = "出库数量不允许为空")
    @ApiModelProperty(value = "出库数量", required = true)
    @Digits(integer = 26, fraction = 4)
    private BigDecimal outboundQuantity;

    private BigDecimal expectedOutboundQuantity;


}