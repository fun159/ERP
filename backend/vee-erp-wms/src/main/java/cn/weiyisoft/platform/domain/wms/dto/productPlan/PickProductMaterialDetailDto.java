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
class PickProductMaterialDetailDto {

    @ApiModelProperty(value = "原材料id", required = true)
    private Long productPlanItemMaterialId;

    @ApiModelProperty(value = "添加量")
    private BigDecimal addQuantity;

    @ApiModelProperty(value = "skuSn，手工添加的原料需要填写该字段")
    private String skuSn;

    @ApiModelProperty(value = "单位，手工添加的原料需要填写该字段")
    private String goodsUnit;




}
