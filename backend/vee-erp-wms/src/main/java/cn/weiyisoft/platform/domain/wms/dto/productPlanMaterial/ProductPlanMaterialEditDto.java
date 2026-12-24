package cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial;

import cn.weiyisoft.platform.domain.wms.entity.ProductPlanMaterial;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-28
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductPlanMaterialEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "计划单号不允许为空")
    @ApiModelProperty(value = "计划单号", required = true)
    private String orderSn;

    @NotNull(message = "计划明细id不允许为空")
    @ApiModelProperty(value = "计划明细id", required = true)
    private Long planItemId;

    @ApiModelProperty(value = "原材料名称")
    private String goodsName;

    @NotNull(message = "原材料id不允许为空")
    @ApiModelProperty(value = "原材料id", required = true)
    private Long spuId;

    @NotBlank(message = "sku_sn不允许为空")
    @ApiModelProperty(value = "sku_sn", required = true)
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @NotBlank(message = "单位不允许为空")
    @ApiModelProperty(value = "单位", required = true)
    private String goodsUnit;

    @ApiModelProperty(value = "标准数量")
    private BigDecimal standardQuantity;

    @ApiModelProperty(value = "添加量")
    private BigDecimal addQuantity;

    @ApiModelProperty(value = "生产工艺")
    private String technology;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    @ApiModelProperty(value = "库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "采购量")
    private BigDecimal purchaseQuantity;

    @ApiModelProperty(value = "已出库数量")
    private BigDecimal outboundQuantity;


    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlanMaterial convertTo() {
        return  new ProductPlanMaterialEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlanMaterial
    * @return
    */
    public static ProductPlanMaterialEditDto convertFrom(ProductPlanMaterial productPlanMaterial) {

        ProductPlanMaterialEditDto productPlanMaterialEditDto = new ProductPlanMaterialEditDtoConvert().reverse().convert(productPlanMaterial);

        return productPlanMaterialEditDto;

    }


    private static class ProductPlanMaterialEditDtoConvert extends  Converter<ProductPlanMaterialEditDto, ProductPlanMaterial> {


        @Override
        protected ProductPlanMaterial doForward(ProductPlanMaterialEditDto productPlanMaterialEditDto) {
            ProductPlanMaterial productPlanMaterial = new ProductPlanMaterial();
            BeanUtils.copyProperties(productPlanMaterialEditDto, productPlanMaterial);
            return productPlanMaterial;
        }

        @Override
        protected ProductPlanMaterialEditDto doBackward(ProductPlanMaterial productPlanMaterial) {
            ProductPlanMaterialEditDto productPlanMaterialEditDto = new ProductPlanMaterialEditDto();
            BeanUtils.copyProperties(productPlanMaterial, productPlanMaterialEditDto);
            return productPlanMaterialEditDto;
        }
    }
}