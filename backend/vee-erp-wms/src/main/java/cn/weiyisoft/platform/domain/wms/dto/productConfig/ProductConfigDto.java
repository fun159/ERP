package cn.weiyisoft.platform.domain.wms.dto.productConfig;

import cn.weiyisoft.platform.domain.wms.dto.productConfigItem.ProductConfigItemDto;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfig;
import cn.weiyisoft.platform.domain.wms.entity.ProductConfigItem;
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


/**
* @author lai
* @date 2020-02-26
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductConfigDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "配置明细")
    private List<ProductConfigItemDto> productConfigItemDtos = Lists.newArrayList();

    /**
    * 实体转dto
    *
    * @return
    */
    public ProductConfig convertTo() {
        return  new ProductConfigDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param productConfig
    * @return
    */
    public static ProductConfigDto convertFrom(ProductConfig productConfig) {

        ProductConfigDto productConfigDto = new ProductConfigDtoConvert().reverse().convert(productConfig);

        return productConfigDto;

    }


    private static class ProductConfigDtoConvert extends  Converter<ProductConfigDto, ProductConfig> {


        @Override
        protected ProductConfig doForward(ProductConfigDto productConfigDto) {
            ProductConfig productConfig = new ProductConfig();
            BeanUtils.copyProperties(productConfigDto, productConfig);
            return productConfig;
        }

        @Override
        protected ProductConfigDto doBackward(ProductConfig productConfig) {
            ProductConfigDto productConfigDto = new ProductConfigDto();
            BeanUtils.copyProperties(productConfig, productConfigDto);
            return productConfigDto;
        }
    }
}