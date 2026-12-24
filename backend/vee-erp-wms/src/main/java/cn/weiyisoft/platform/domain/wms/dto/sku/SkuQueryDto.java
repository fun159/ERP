package cn.weiyisoft.platform.domain.wms.dto.sku;

import cn.weiyisoft.platform.domain.wms.entity.Sku;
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
* @date 2020-02-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SkuQueryDto implements Serializable {


    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "条码")
    private String barcode;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "售价")
    private BigDecimal retailPrice;

    @ApiModelProperty(value = "进价")
    private BigDecimal buyPrice;

    @ApiModelProperty(value = "批发价")
    private BigDecimal batchPrice;

    @ApiModelProperty(value = "重量")
    private BigDecimal weight;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;



    @ApiModelProperty(value = "搜索条件（商品名称、规格、货号、条码）")
    private String searchText;

    /**
    * 实体转dto
    *
    * @return
    */
    public Sku convertTo() {
        return  new SkuQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param sku
    * @return
    */
    public static SkuQueryDto convertFrom(Sku sku) {

        SkuQueryDto skuQueryDto = new SkuQueryDtoConvert().reverse().convert(sku);

        return skuQueryDto;

    }


    private static class SkuQueryDtoConvert extends  Converter<SkuQueryDto, Sku> {


        @Override
        protected Sku doForward(SkuQueryDto skuQueryDto) {
            Sku sku = new Sku();
            BeanUtils.copyProperties(skuQueryDto, sku);
            return sku;
        }

        @Override
        protected SkuQueryDto doBackward(Sku sku) {
            SkuQueryDto skuQueryDto = new SkuQueryDto();
            BeanUtils.copyProperties(sku, skuQueryDto);
            return skuQueryDto;
        }
    }
}