package cn.weiyisoft.platform.domain.wms.dto.productPlanItem;

import cn.weiyisoft.platform.domain.wms.dto.productPlanMaterial.ProductPlanMaterialDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductPlanItem;
import com.google.common.collect.Lists;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.math.BigDecimal;
import java.io.Serializable;
import java.util.List;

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
public class ProductPlanItemDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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

    @ApiModelProperty(value = "已入库数量")
    private BigDecimal inboundQuantity;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "库存")
    private BigDecimal stock;


    @ApiModelProperty(value = "物料列表")
    private List<ProductPlanMaterialDto> productPlanMaterialDtoList = Lists.newArrayList();

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlanItem convertTo() {
        return  new ProductPlanItemDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlanItem
    * @return
    */
    public static ProductPlanItemDto convertFrom(ProductPlanItem productPlanItem) {

        ProductPlanItemDto productPlanItemDto = new ProductPlanItemDtoConvert().reverse().convert(productPlanItem);

        return productPlanItemDto;

    }


    private static class ProductPlanItemDtoConvert extends  Converter<ProductPlanItemDto, ProductPlanItem> {


        @Override
        protected ProductPlanItem doForward(ProductPlanItemDto productPlanItemDto) {
            ProductPlanItem productPlanItem = new ProductPlanItem();
            BeanUtils.copyProperties(productPlanItemDto, productPlanItem);
            return productPlanItem;
        }

        @Override
        protected ProductPlanItemDto doBackward(ProductPlanItem productPlanItem) {
            ProductPlanItemDto productPlanItemDto = new ProductPlanItemDto();
            BeanUtils.copyProperties(productPlanItem, productPlanItemDto);
            return productPlanItemDto;
        }
    }
}