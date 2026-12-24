package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public
class GenProductPlanItemMaterialDto{

    @NotNull(message = "原材料id不允许为空")
    @ApiModelProperty(value = "原材料id", required = true)
    private Long productPlanItemMaterialId;

    @ApiModelProperty(value = "采购量")
    private BigDecimal purchaseQuantity;
}
