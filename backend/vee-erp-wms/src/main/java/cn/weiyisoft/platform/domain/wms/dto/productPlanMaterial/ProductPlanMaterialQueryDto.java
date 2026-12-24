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

/**
* @author lai
* @date 2020-02-28
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductPlanMaterialQueryDto implements Serializable {


    @ApiModelProperty(value = "计划单号")
    private String orderSn;

    @ApiModelProperty(value = "计划明细id")
    private Long planItemId;

    @ApiModelProperty(value = "原材料名称")
    private String goodsName;

    @ApiModelProperty(value = "原材料id")
    private Long spuId;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "标准数量")
    private BigDecimal standardQuantity;

    @ApiModelProperty(value = "添加量")
    private BigDecimal addQuantity;

    @ApiModelProperty(value = "生产工艺")
    private String technology;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "已出库数量")
    private BigDecimal outboundQuantity;

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlanMaterial convertTo() {
        return  new ProductPlanMaterialQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlanMaterial
    * @return
    */
    public static ProductPlanMaterialQueryDto convertFrom(ProductPlanMaterial productPlanMaterial) {

        ProductPlanMaterialQueryDto productPlanMaterialQueryDto = new ProductPlanMaterialQueryDtoConvert().reverse().convert(productPlanMaterial);

        return productPlanMaterialQueryDto;

    }


    private static class ProductPlanMaterialQueryDtoConvert extends  Converter<ProductPlanMaterialQueryDto, ProductPlanMaterial> {


        @Override
        protected ProductPlanMaterial doForward(ProductPlanMaterialQueryDto productPlanMaterialQueryDto) {
            ProductPlanMaterial productPlanMaterial = new ProductPlanMaterial();
            BeanUtils.copyProperties(productPlanMaterialQueryDto, productPlanMaterial);
            return productPlanMaterial;
        }

        @Override
        protected ProductPlanMaterialQueryDto doBackward(ProductPlanMaterial productPlanMaterial) {
            ProductPlanMaterialQueryDto productPlanMaterialQueryDto = new ProductPlanMaterialQueryDto();
            BeanUtils.copyProperties(productPlanMaterial, productPlanMaterialQueryDto);
            return productPlanMaterialQueryDto;
        }
    }
}