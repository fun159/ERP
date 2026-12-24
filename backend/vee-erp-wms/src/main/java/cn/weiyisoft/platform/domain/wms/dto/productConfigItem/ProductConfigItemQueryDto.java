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
public class ProductConfigItemQueryDto implements Serializable {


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

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductConfigItem convertTo() {
        return  new ProductConfigItemQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productConfigItem
    * @return
    */
    public static ProductConfigItemQueryDto convertFrom(ProductConfigItem productConfigItem) {

        ProductConfigItemQueryDto productConfigItemQueryDto = new ProductConfigItemQueryDtoConvert().reverse().convert(productConfigItem);

        return productConfigItemQueryDto;

    }


    private static class ProductConfigItemQueryDtoConvert extends  Converter<ProductConfigItemQueryDto, ProductConfigItem> {


        @Override
        protected ProductConfigItem doForward(ProductConfigItemQueryDto productConfigItemQueryDto) {
            ProductConfigItem productConfigItem = new ProductConfigItem();
            BeanUtils.copyProperties(productConfigItemQueryDto, productConfigItem);
            return productConfigItem;
        }

        @Override
        protected ProductConfigItemQueryDto doBackward(ProductConfigItem productConfigItem) {
            ProductConfigItemQueryDto productConfigItemQueryDto = new ProductConfigItemQueryDto();
            BeanUtils.copyProperties(productConfigItem, productConfigItemQueryDto);
            return productConfigItemQueryDto;
        }
    }
}