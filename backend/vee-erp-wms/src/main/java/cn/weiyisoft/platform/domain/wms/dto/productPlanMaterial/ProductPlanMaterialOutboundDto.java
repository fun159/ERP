package cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial;

import cn.weiyisoft.platform.domain.wms.entity.ProductPlanMaterial;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;


/**
* @author lai
* @date 2020-02-28
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductPlanMaterialOutboundDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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

    @ApiModelProperty(value = "库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "实时库存")
    private BigDecimal realStock;

    @ApiModelProperty(value = "采购量")
    private BigDecimal purchaseQuantity;

    @ApiModelProperty(value = "已出库数量")
    private BigDecimal outboundQuantity = BigDecimal.ZERO;

    @ApiModelProperty(value = "待出库数量")
    public BigDecimal getWaitOutboundQuantity() {
        return addQuantity.subtract(outboundQuantity);
    }

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlanMaterial convertTo() {
        return  new ProductPlanMaterialDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlanMaterial
    * @return
    */
    public static ProductPlanMaterialOutboundDto convertFrom(ProductPlanMaterial productPlanMaterial) {

        ProductPlanMaterialOutboundDto productPlanMaterialDto = new ProductPlanMaterialDtoConvert().reverse().convert(productPlanMaterial);

        return productPlanMaterialDto;

    }


    private static class ProductPlanMaterialDtoConvert extends  Converter<ProductPlanMaterialOutboundDto, ProductPlanMaterial> {


        @Override
        protected ProductPlanMaterial doForward(ProductPlanMaterialOutboundDto productPlanMaterialDto) {
            ProductPlanMaterial productPlanMaterial = new ProductPlanMaterial();
            BeanUtils.copyProperties(productPlanMaterialDto, productPlanMaterial);
            return productPlanMaterial;
        }

        @Override
        protected ProductPlanMaterialOutboundDto doBackward(ProductPlanMaterial productPlanMaterial) {
            ProductPlanMaterialOutboundDto productPlanMaterialDto = new ProductPlanMaterialOutboundDto();
            BeanUtils.copyProperties(productPlanMaterial, productPlanMaterialDto);
            return productPlanMaterialDto;
        }
    }
}