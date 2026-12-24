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

/**
* @author lai
* @date 2020-03-03
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PurchaseDetailQueryDto implements Serializable {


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

    @ApiModelProperty(value = "采购价格")
    private BigDecimal price;

    @ApiModelProperty(value = "采购数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "生产工艺")
    private String technology;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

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
        return  new PurchaseDetailQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param purchaseDetail
    * @return
    */
    public static PurchaseDetailQueryDto convertFrom(PurchaseDetail purchaseDetail) {

        PurchaseDetailQueryDto purchaseDetailQueryDto = new PurchaseDetailQueryDtoConvert().reverse().convert(purchaseDetail);

        return purchaseDetailQueryDto;

    }


    private static class PurchaseDetailQueryDtoConvert extends  Converter<PurchaseDetailQueryDto, PurchaseDetail> {


        @Override
        protected PurchaseDetail doForward(PurchaseDetailQueryDto purchaseDetailQueryDto) {
            PurchaseDetail purchaseDetail = new PurchaseDetail();
            BeanUtils.copyProperties(purchaseDetailQueryDto, purchaseDetail);
            return purchaseDetail;
        }

        @Override
        protected PurchaseDetailQueryDto doBackward(PurchaseDetail purchaseDetail) {
            PurchaseDetailQueryDto purchaseDetailQueryDto = new PurchaseDetailQueryDto();
            BeanUtils.copyProperties(purchaseDetail, purchaseDetailQueryDto);
            return purchaseDetailQueryDto;
        }
    }
}
