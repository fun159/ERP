package cn.weiyisoft.platform.domain.wms.dto.sku;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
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

import javax.persistence.Column;


/**
* @author lai
* @date 2020-02-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SkuDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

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

    public String getRetailPriceStr(){
        return BigDecimalUtil.formatMoney(this.retailPrice);
    }

    @ApiModelProperty(value = "进价")
    private BigDecimal buyPrice;

    @ApiModelProperty(value = "进价")
    public String getBuyPriceStr(){
        return BigDecimalUtil.formatMoney(this.buyPrice);
    }


    @ApiModelProperty(value = "批发价")
    private BigDecimal batchPrice;

    public String getBatchPricePriceStr(){
        return BigDecimalUtil.formatMoney(this.batchPrice);
    }


    @ApiModelProperty(value = "重量")
    private BigDecimal weight;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty("总库存")
    private BigDecimal totalStock;


    @ApiModelProperty("总库存")
    private String getTotalStockStr() {
        return BigDecimalUtil.formatMoney(this.totalStock);
    }


    @ApiModelProperty("库存预警阈值")
    private BigDecimal alertStockThreshold;

    /**
    * 实体转dto
    *
    * @return
    */
    public Sku convertTo() {
        return  new SkuDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param sku
    * @return
    */
    public static SkuDto convertFrom(Sku sku) {

        SkuDto skuDto = new SkuDtoConvert().reverse().convert(sku);

        return skuDto;

    }


    private static class SkuDtoConvert extends  Converter<SkuDto, Sku> {


        @Override
        protected Sku doForward(SkuDto skuDto) {
            Sku sku = new Sku();
            BeanUtils.copyProperties(skuDto, sku);
            return sku;
        }

        @Override
        protected SkuDto doBackward(Sku sku) {
            SkuDto skuDto = new SkuDto();
            BeanUtils.copyProperties(sku, skuDto);
            return skuDto;
        }
    }
}