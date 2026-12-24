package cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail;

import cn.weiyisoft.platform.domain.wms.entity.PurchaseDetail;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;


/**
* @author lai
* @date 2020-03-03
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SalesOutboundDetailDto implements Serializable {

    @ApiModelProperty(value = "销售明细id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private Long orderId;

    @ApiModelProperty(value = "销售单单号")
    private String orderSn;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "规格")
    private String specification;


    @ApiModelProperty(value = "销售数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "已出数量")
    private BigDecimal outboundQuantity;

    @ApiModelProperty(value = "库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "待出库数量")
    public BigDecimal getWaitOutboundQuantity() {
        return quantity.subtract(outboundQuantity);
    }

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    /**
    * 实体转dto
    *
    * @return
    */
    public PurchaseDetail convertTo() {
        return  new SalesOutboundDetailDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param purchaseDetail
    * @return
    */
    public static SalesOutboundDetailDto convertFrom(PurchaseDetail purchaseDetail) {

        SalesOutboundDetailDto salesOutboundDetailDto = new SalesOutboundDetailDtoConvert().reverse().convert(purchaseDetail);

        return salesOutboundDetailDto;

    }


    private static class SalesOutboundDetailDtoConvert extends  Converter<SalesOutboundDetailDto, PurchaseDetail> {


        @Override
        protected PurchaseDetail doForward(SalesOutboundDetailDto salesOutboundDetailDto) {
            PurchaseDetail purchaseDetail = new PurchaseDetail();
            BeanUtils.copyProperties(salesOutboundDetailDto, purchaseDetail);
            return purchaseDetail;
        }

        @Override
        protected SalesOutboundDetailDto doBackward(PurchaseDetail purchaseDetail) {
            SalesOutboundDetailDto salesOutboundDetailDto = new SalesOutboundDetailDto();
            BeanUtils.copyProperties(purchaseDetail, salesOutboundDetailDto);
            return salesOutboundDetailDto;
        }
    }
}