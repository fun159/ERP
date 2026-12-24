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


/**
* @author lai
* @date 2020-02-26
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductConfigItemDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "配置id")
    private Long configId;

    @ApiModelProperty(value = "原材料id")
    private Long spuId;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "工艺")
    private String technology;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "原料名称")
    private String goodsName;

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductConfigItem convertTo() {
        return  new ProductConfigItemDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productConfigItem
    * @return
    */
    public static ProductConfigItemDto convertFrom(ProductConfigItem productConfigItem) {

        ProductConfigItemDto productConfigItemDto = new ProductConfigItemDtoConvert().reverse().convert(productConfigItem);

        return productConfigItemDto;

    }


    private static class ProductConfigItemDtoConvert extends  Converter<ProductConfigItemDto, ProductConfigItem> {


        @Override
        protected ProductConfigItem doForward(ProductConfigItemDto productConfigItemDto) {
            ProductConfigItem productConfigItem = new ProductConfigItem();
            BeanUtils.copyProperties(productConfigItemDto, productConfigItem);
            return productConfigItem;
        }

        @Override
        protected ProductConfigItemDto doBackward(ProductConfigItem productConfigItem) {
            ProductConfigItemDto productConfigItemDto = new ProductConfigItemDto();
            BeanUtils.copyProperties(productConfigItem, productConfigItemDto);
            return productConfigItemDto;
        }
    }
}