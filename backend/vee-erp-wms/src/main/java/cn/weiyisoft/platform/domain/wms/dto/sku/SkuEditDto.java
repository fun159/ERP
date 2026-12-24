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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SkuEditDto implements Serializable {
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

    @NotNull(message = "售价不允许为空")
    @ApiModelProperty(value = "售价", required = true)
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

    @ApiModelProperty("库存预警阈值")
    private BigDecimal alertStockThreshold;


    /**
    * 实体转dto
    *
    * @return
    */
    public Sku convertTo() {
        return  new SkuEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param sku
    * @return
    */
    public static SkuEditDto convertFrom(Sku sku) {

        SkuEditDto skuEditDto = new SkuEditDtoConvert().reverse().convert(sku);

        return skuEditDto;

    }


    private static class SkuEditDtoConvert extends  Converter<SkuEditDto, Sku> {


        @Override
        protected Sku doForward(SkuEditDto skuEditDto) {
            Sku sku = new Sku();
            BeanUtils.copyProperties(skuEditDto, sku);
            return sku;
        }

        @Override
        protected SkuEditDto doBackward(Sku sku) {
            SkuEditDto skuEditDto = new SkuEditDto();
            BeanUtils.copyProperties(sku, skuEditDto);
            return skuEditDto;
        }
    }
}