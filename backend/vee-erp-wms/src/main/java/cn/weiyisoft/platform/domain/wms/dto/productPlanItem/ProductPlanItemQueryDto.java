package cn.weiyisoft.platform.domain.wms.dto.productPlanItem;

import cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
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
public class ProductPlanItemQueryDto implements Serializable {


    @ApiModelProperty(value = "生产计划id")
    private Long planId;

    @ApiModelProperty(value = "生产单号")
    private String orderSn;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "价格")
    private BigDecimal price;

    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlanItem convertTo() {
        return  new ProductPlanItemQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlanItem
    * @return
    */
    public static ProductPlanItemQueryDto convertFrom(ProductPlanItem productPlanItem) {

        ProductPlanItemQueryDto productPlanItemQueryDto = new ProductPlanItemQueryDtoConvert().reverse().convert(productPlanItem);

        return productPlanItemQueryDto;

    }


    private static class ProductPlanItemQueryDtoConvert extends  Converter<ProductPlanItemQueryDto, ProductPlanItem> {


        @Override
        protected ProductPlanItem doForward(ProductPlanItemQueryDto productPlanItemQueryDto) {
            ProductPlanItem productPlanItem = new ProductPlanItem();
            BeanUtils.copyProperties(productPlanItemQueryDto, productPlanItem);
            return productPlanItem;
        }

        @Override
        protected ProductPlanItemQueryDto doBackward(ProductPlanItem productPlanItem) {
            ProductPlanItemQueryDto productPlanItemQueryDto = new ProductPlanItemQueryDto();
            BeanUtils.copyProperties(productPlanItem, productPlanItemQueryDto);
            return productPlanItemQueryDto;
        }
    }
}