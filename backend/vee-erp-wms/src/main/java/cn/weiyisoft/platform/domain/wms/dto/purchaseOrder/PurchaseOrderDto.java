package cn.weiyisoft.platform.domain.wms.dto.purchaseOrder;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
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
import java.util.List;


/**
* @author lai
* @date 2020-03-03
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PurchaseOrderDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "采购员id")
    private Long userId;

    @ApiModelProperty(value = "采购员姓名")
    private String userName;

    @ApiModelProperty(value = "采购时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;



    @ApiModelProperty(value = "供应商id")
    private Long supplierId;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "客户电话")
    private String supplierPhone;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "销售时间")
    public String getPurchaseDateStr() {
        return org.apache.commons.lang3.StringUtils.trimToEmpty(DateUtil.format(this.getOccurTime(), "yyyy-MM-dd"));
    }

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    @ApiModelProperty(value = "创建部门")
    private Long deptId;

    /**
     * 批次号
     */
    @ApiModelProperty(value = "批次号")
    private String batchSn;


    /**
     * 付款状态（0：未付款，1：已 付款）
     */
    @ApiModelProperty(value = "付款状态（0：未付款，1：已 付款）")
    private Integer paymentStatus;


    /**
     * 入库状态（0：未入库，1：已入库）
     */
    @ApiModelProperty(value = "入库状态（0：未入库，1：已入库）")
    private Integer inboundStatus;

    @ApiModelProperty(value = "订单总额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "订单总额")
    public String getTotalAmountStr() {
        return BigDecimalUtil.formatMoney(this.getTotalAmount());
    }

    @ApiModelProperty(value = "销售总金额")
    private String totalAmountStr;

    @ApiModelProperty(value = "已付款总额")
    private BigDecimal payedAmount;

    public String getPayedAmountStr() {
        return BigDecimalUtil.formatMoney(this.getPayedAmount());
    }

    @ApiModelProperty(value = "总数量")
    private BigDecimal totalQuantity;

    @ApiModelProperty(value = "总数量")
    public String getTotalQuantityStr() {
        return BigDecimalUtil.formatMoney(this.getTotalQuantity());
    }

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "采购明细列表")
    private List<PurchaseDetailDto> purchaseDetailDtoList = Lists.newArrayList();




    /**
    * 实体转dto
    *
    * @return
    */
    public PurchaseOrder convertTo() {
        return  new PurchaseOrderDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param purchaseOrder
    * @return
    */
    public static PurchaseOrderDto convertFrom(PurchaseOrder purchaseOrder) {

        PurchaseOrderDto purchaseOrderDto = new PurchaseOrderDtoConvert().reverse().convert(purchaseOrder);

        return purchaseOrderDto;

    }


    private static class PurchaseOrderDtoConvert extends  Converter<PurchaseOrderDto, PurchaseOrder> {


        @Override
        protected PurchaseOrder doForward(PurchaseOrderDto purchaseOrderDto) {
            PurchaseOrder purchaseOrder = new PurchaseOrder();
            BeanUtils.copyProperties(purchaseOrderDto, purchaseOrder);
            return purchaseOrder;
        }

        @Override
        protected PurchaseOrderDto doBackward(PurchaseOrder purchaseOrder) {
            PurchaseOrderDto purchaseOrderDto = new PurchaseOrderDto();
            BeanUtils.copyProperties(purchaseOrder, purchaseOrderDto);
            return purchaseOrderDto;
        }
    }
}
