package cn.weiyisoft.platform.domain.wms.dto.productConfigItem;

import cn.weiyisoft.platform.domain.wms.entity.ProductConfigItem;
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

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-26
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductConfigItemEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotNull(message = "请选择原材料")
    @ApiModelProperty(value = "原材料id", required = true)
    private Long spuId;

    @NotBlank(message = "请选择规格")
    @ApiModelProperty(value = "sku_sn", required = true)
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @NotNull(message = "请输入数量")
    @Min(value = 0, message = "数量不允许小于0")
    @ApiModelProperty(value = "数量", required = true)
    private BigDecimal quantity;

    @ApiModelProperty(value = "工艺")
    private String technology;



    /**
    * 实体转dto
    *
    * @return
    */
    public ProductConfigItem convertTo() {
        return  new ProductConfigItemEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productConfigItem
    * @return
    */
    public static ProductConfigItemEditDto convertFrom(ProductConfigItem productConfigItem) {

        ProductConfigItemEditDto productConfigItemEditDto = new ProductConfigItemEditDtoConvert().reverse().convert(productConfigItem);

        return productConfigItemEditDto;

    }


    private static class ProductConfigItemEditDtoConvert extends  Converter<ProductConfigItemEditDto, ProductConfigItem> {


        @Override
        protected ProductConfigItem doForward(ProductConfigItemEditDto productConfigItemEditDto) {
            ProductConfigItem productConfigItem = new ProductConfigItem();
            BeanUtils.copyProperties(productConfigItemEditDto, productConfigItem);
            return productConfigItem;
        }

        @Override
        protected ProductConfigItemEditDto doBackward(ProductConfigItem productConfigItem) {
            ProductConfigItemEditDto productConfigItemEditDto = new ProductConfigItemEditDto();
            BeanUtils.copyProperties(productConfigItem, productConfigItemEditDto);
            return productConfigItemEditDto;
        }
    }
}