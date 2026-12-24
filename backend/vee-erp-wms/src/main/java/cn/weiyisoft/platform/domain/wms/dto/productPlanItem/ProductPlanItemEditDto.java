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
public class ProductPlanItemEditDto implements Serializable {

    @NotNull(message = "商品id不允许为空")
    @ApiModelProperty(value = "商品id", required = true)
    private Long spuId;


    @NotBlank(message = "单位不允许为空")
    @ApiModelProperty(value = "单位", required = true)
    private String goodsUnit;

    @NotBlank(message = "sku_sn不允许为空")
    @ApiModelProperty(value = "sku_sn", required = true)
    private String skuSn;



    @NotNull(message = "数量不允许为空")
    @ApiModelProperty(value = "价格")
    private BigDecimal price;

    @NotNull(message = "数量不允许为空")
    @ApiModelProperty(value = "数量", required = true)
    private BigDecimal quantity;


    /**
    * 实体转dto
    *
    * @return
    */
    public ProductPlanItem convertTo() {
        return  new ProductPlanItemEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productPlanItem
    * @return
    */
    public static ProductPlanItemEditDto convertFrom(ProductPlanItem productPlanItem) {

        ProductPlanItemEditDto productPlanItemEditDto = new ProductPlanItemEditDtoConvert().reverse().convert(productPlanItem);

        return productPlanItemEditDto;

    }


    private static class ProductPlanItemEditDtoConvert extends  Converter<ProductPlanItemEditDto, ProductPlanItem> {


        @Override
        protected ProductPlanItem doForward(ProductPlanItemEditDto productPlanItemEditDto) {
            ProductPlanItem productPlanItem = new ProductPlanItem();
            BeanUtils.copyProperties(productPlanItemEditDto, productPlanItem);
            return productPlanItem;
        }

        @Override
        protected ProductPlanItemEditDto doBackward(ProductPlanItem productPlanItem) {
            ProductPlanItemEditDto productPlanItemEditDto = new ProductPlanItemEditDto();
            BeanUtils.copyProperties(productPlanItem, productPlanItemEditDto);
            return productPlanItemEditDto;
        }
    }
}