package cn.weiyisoft.platform.domain.wms.dto.productConfig;

import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemEditDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfig;
import com.google.common.collect.Lists;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import java.util.List;

import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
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
public class ProductConfigEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotNull(message = "请先选择商品")
    @ApiModelProperty(value = "商品id", required = true)
    private Long spuId;

    @NotBlank(message = "请选择规格")
    @ApiModelProperty(value = "sku_sn", required = true)
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @Valid
    @NotEmpty(message = "请填入所需要原料")
    @ApiModelProperty(value = "单位", required = true)
    List<ProductConfigItemEditDto> productConfigItemEditDtoList = Lists.newArrayList();



    /**
    * 实体转dto
    *
    * @return
    */
    public ProductConfig convertTo() {
        return  new ProductConfigEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productConfig
    * @return
    */
    public static ProductConfigEditDto convertFrom(ProductConfig productConfig) {

        ProductConfigEditDto productConfigEditDto = new ProductConfigEditDtoConvert().reverse().convert(productConfig);

        return productConfigEditDto;

    }


    private static class ProductConfigEditDtoConvert extends  Converter<ProductConfigEditDto, ProductConfig> {


        @Override
        protected ProductConfig doForward(ProductConfigEditDto productConfigEditDto) {
            ProductConfig productConfig = new ProductConfig();
            BeanUtils.copyProperties(productConfigEditDto, productConfig);
            return productConfig;
        }

        @Override
        protected ProductConfigEditDto doBackward(ProductConfig productConfig) {
            ProductConfigEditDto productConfigEditDto = new ProductConfigEditDto();
            BeanUtils.copyProperties(productConfig, productConfigEditDto);
            return productConfigEditDto;
        }
    }
}