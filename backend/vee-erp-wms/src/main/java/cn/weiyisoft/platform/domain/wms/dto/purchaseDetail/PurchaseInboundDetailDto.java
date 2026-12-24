package cn.weiyisoft.platform.domain.wms.dto.purchaseDetail;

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
import java.sql.Timestamp;


/**
* @author lai
* @date 2020-03-03
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PurchaseInboundDetailDto implements Serializable {

    @ApiModelProperty(value = "采购明细id")
    private Long id;

    @ApiModelProperty(value = "名称")
    private Long orderId;

    @ApiModelProperty(value = "采购单单号")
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


    @ApiModelProperty(value = "采购数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "已入库数量")
    private BigDecimal inboundQuantity;

    @ApiModelProperty(value = "库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "待入库数量")
    public BigDecimal getWaitInboundQuantity() {
        return quantity.subtract(inboundQuantity);
    }



    @ApiModelProperty(value = "货号")
    private String goodsSn;

    /**
    * 实体转dto
    *
    * @return
    */
    public PurchaseDetail convertTo() {
        return  new PurchaseInboundDetailDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param purchaseDetail
    * @return
    */
    public static PurchaseInboundDetailDto convertFrom(PurchaseDetail purchaseDetail) {

        PurchaseInboundDetailDto purchaseInboundDetailDto = new PurchaseInboundDetailDtoConvert().reverse().convert(purchaseDetail);

        return purchaseInboundDetailDto;

    }


    private static class PurchaseInboundDetailDtoConvert extends  Converter<PurchaseInboundDetailDto, PurchaseDetail> {


        @Override
        protected PurchaseDetail doForward(PurchaseInboundDetailDto purchaseInboundDetailDto) {
            PurchaseDetail purchaseDetail = new PurchaseDetail();
            BeanUtils.copyProperties(purchaseInboundDetailDto, purchaseDetail);
            return purchaseDetail;
        }

        @Override
        protected PurchaseInboundDetailDto doBackward(PurchaseDetail purchaseDetail) {
            PurchaseInboundDetailDto purchaseInboundDetailDto = new PurchaseInboundDetailDto();
            BeanUtils.copyProperties(purchaseDetail, purchaseInboundDetailDto);
            return purchaseInboundDetailDto;
        }
    }
}