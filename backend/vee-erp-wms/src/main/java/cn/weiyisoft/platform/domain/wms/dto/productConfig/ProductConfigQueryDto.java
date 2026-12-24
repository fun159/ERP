package cn.weiyisoft.platform.domain.wms.dto.productConfig;

import cn.weiyisoft.platform.domain.wms.entity.ProductConfig;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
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
public class ProductConfigQueryDto implements Serializable {


    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private String deptId;

    @ApiModelProperty(value = "搜索关键字（商品名称/货号）")
    private String searchText;

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductConfig convertTo() {
        return  new ProductConfigQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productConfig
    * @return
    */
    public static ProductConfigQueryDto convertFrom(ProductConfig productConfig) {

        ProductConfigQueryDto productConfigQueryDto = new ProductConfigQueryDtoConvert().reverse().convert(productConfig);

        return productConfigQueryDto;

    }


    private static class ProductConfigQueryDtoConvert extends  Converter<ProductConfigQueryDto, ProductConfig> {


        @Override
        protected ProductConfig doForward(ProductConfigQueryDto productConfigQueryDto) {
            ProductConfig productConfig = new ProductConfig();
            BeanUtils.copyProperties(productConfigQueryDto, productConfig);
            return productConfig;
        }

        @Override
        protected ProductConfigQueryDto doBackward(ProductConfig productConfig) {
            ProductConfigQueryDto productConfigQueryDto = new ProductConfigQueryDto();
            BeanUtils.copyProperties(productConfig, productConfigQueryDto);
            return productConfigQueryDto;
        }
    }
}