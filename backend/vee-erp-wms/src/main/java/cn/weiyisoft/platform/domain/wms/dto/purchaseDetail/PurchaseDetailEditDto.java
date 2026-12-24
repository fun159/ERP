package cn.weiyisoft.platform.domain.wms.dto.purchaseDetail;

import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-03
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PurchaseDetailEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;


    @NotNull(message = "商品id不允许为空")
    @ApiModelProperty(value = "商品id", required = true)
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @NotBlank(message = "sku_sn不允许为空")
    @ApiModelProperty(value = "sku_sn", required = true)
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;

    @NotNull(message = "采购价格不允许为空")
    @ApiModelProperty(value = "采购价格", required = true)
    private BigDecimal price;

    @NotNull(message = "采购数量不允许为空")
    @ApiModelProperty(value = "采购数量", required = true)
    private BigDecimal quantity;

    @ApiModelProperty(value = "生产工艺")
    private String technology;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "外币价格")
    private BigDecimal foreignPrice;

    /**
    * 实体转dto
    *
    * @return
    */
    public PurchaseDetail convertTo() {
        return  new PurchaseDetailEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param purchaseDetail
    * @return
    */
    public static PurchaseDetailEditDto convertFrom(PurchaseDetail purchaseDetail) {

        PurchaseDetailEditDto purchaseDetailEditDto = new PurchaseDetailEditDtoConvert().reverse().convert(purchaseDetail);

        return purchaseDetailEditDto;

    }


    private static class PurchaseDetailEditDtoConvert extends  Converter<PurchaseDetailEditDto, PurchaseDetail> {


        @Override
        protected PurchaseDetail doForward(PurchaseDetailEditDto purchaseDetailEditDto) {
            PurchaseDetail purchaseDetail = new PurchaseDetail();
            BeanUtils.copyProperties(purchaseDetailEditDto, purchaseDetail);
            return purchaseDetail;
        }

        @Override
        protected PurchaseDetailEditDto doBackward(PurchaseDetail purchaseDetail) {
            PurchaseDetailEditDto purchaseDetailEditDto = new PurchaseDetailEditDto();
            BeanUtils.copyProperties(purchaseDetail, purchaseDetailEditDto);
            return purchaseDetailEditDto;
        }
    }
}
