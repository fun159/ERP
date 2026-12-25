package cn.weiyisoft.platform.domain.wms.dto.productPlan;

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
public class ProductPlanInboundDetailDto implements Serializable {

    @ApiModelProperty(value = "计划明细id")
    private Long id;

    @ApiModelProperty(value = "生产计划单id")
    private Long orderId;

    @ApiModelProperty(value = "计划单单号")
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
        return inspected ? requestedInboundQuantity : quantity.subtract(inboundQuantity);
    }

    private boolean inspected;
    private Long inboundRequestId;
    private BigDecimal requestedInboundQuantity;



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
    public static ProductPlanInboundDetailDto convertFrom(PurchaseDetail purchaseDetail) {

        ProductPlanInboundDetailDto purchaseInboundDetailDto = new PurchaseInboundDetailDtoConvert().reverse().convert(purchaseDetail);

        return purchaseInboundDetailDto;

    }


    private static class PurchaseInboundDetailDtoConvert extends  Converter<ProductPlanInboundDetailDto, PurchaseDetail> {


        @Override
        protected PurchaseDetail doForward(ProductPlanInboundDetailDto purchaseInboundDetailDto) {
            PurchaseDetail purchaseDetail = new PurchaseDetail();
            BeanUtils.copyProperties(purchaseInboundDetailDto, purchaseDetail);
            return purchaseDetail;
        }

        @Override
        protected ProductPlanInboundDetailDto doBackward(PurchaseDetail purchaseDetail) {
            ProductPlanInboundDetailDto purchaseInboundDetailDto = new ProductPlanInboundDetailDto();
            BeanUtils.copyProperties(purchaseDetail, purchaseInboundDetailDto);
            return purchaseInboundDetailDto;
        }
    }
}