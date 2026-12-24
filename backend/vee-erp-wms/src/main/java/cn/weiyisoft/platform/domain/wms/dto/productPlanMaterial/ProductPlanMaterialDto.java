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
public class ProductPlanMaterialDto implements Serializable {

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
    private BigDecimal outboundQuantity;

    @ApiModelProperty(value = "价格")
    private BigDecimal price;

    @ApiModelProperty(value = "型号")
    private String model;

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
    public static ProductPlanMaterialDto convertFrom(ProductPlanMaterial productPlanMaterial) {

        ProductPlanMaterialDto productPlanMaterialDto = new ProductPlanMaterialDtoConvert().reverse().convert(productPlanMaterial);

        return productPlanMaterialDto;

    }


    private static class ProductPlanMaterialDtoConvert extends  Converter<ProductPlanMaterialDto, ProductPlanMaterial> {


        @Override
        protected ProductPlanMaterial doForward(ProductPlanMaterialDto productPlanMaterialDto) {
            ProductPlanMaterial productPlanMaterial = new ProductPlanMaterial();
            BeanUtils.copyProperties(productPlanMaterialDto, productPlanMaterial);
            return productPlanMaterial;
        }

        @Override
        protected ProductPlanMaterialDto doBackward(ProductPlanMaterial productPlanMaterial) {
            ProductPlanMaterialDto productPlanMaterialDto = new ProductPlanMaterialDto();
            BeanUtils.copyProperties(productPlanMaterial, productPlanMaterialDto);
            return productPlanMaterialDto;
        }
    }
}