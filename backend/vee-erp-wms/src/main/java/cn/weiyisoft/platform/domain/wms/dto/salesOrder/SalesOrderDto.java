package cn.weiyisoft.platform.domain.wms.dto.salesOrder;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.maindata.dto.company.CompanyDto;
import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;


/**
* @author lai
* @date 2020-03-04
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SalesOrderDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "销售员id")
    private Long userId;

    @ApiModelProperty(value = "销售员姓名")
    private String userName;

    @ApiModelProperty(value = "销售员真实姓名")
    private String realName;

    @ApiModelProperty(value = "销售时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

    @ApiModelProperty(value = "销售时间")
    public String getSalesDateStr() {
        return org.apache.commons.lang3.StringUtils.trimToEmpty(DateUtil.format(this.getOccurTime(), "yyyy-MM-dd"));
    }

    @ApiModelProperty(value = "关联合同id")
    private Long relateContractId;

    @ApiModelProperty(value = "关联合同名称")
    private String relateContractName;

    @ApiModelProperty(value = "客户id")
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "客户联系人")
    private String contactPeople;

    @ApiModelProperty(value = "客户地址")
    private String address;

    @ApiModelProperty(value = "客户电话")
    private String customerPhone;

    @ApiModelProperty(value = "销售员电话")
    private String salePhone;

    @ApiModelProperty(value = "是否中间商")
    private Integer isMiddleman;

    @ApiModelProperty(value = "中间商id")
    private Long middlemanId;

    @ApiModelProperty(value = "是否有外贸公司")
    private Integer isForeignTradeCop;

    @ApiModelProperty(value = "外贸公司名称")
    private String foreignTradeCopName;

    @ApiModelProperty(value = "中间商名称")
    private String middlemanName;

    @ApiModelProperty(value = "外贸公司id")
    private Long foreignTradeCopId;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "出库状态（0：未出库，1：已出库）")
    private Integer outboundStatus;

    @ApiModelProperty(value = "收款状态（0：未收款，1：已收款）")
    private Integer paymentStatus;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;


    @ApiModelProperty(value = "订单总额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "订单总额")
    public String getTotalAmountStr() {
        return BigDecimalUtil.formatMoney(this.getTotalAmount());
    }

    @ApiModelProperty(value = "销售总金额")
    private String totalAmountStr;

    @ApiModelProperty(value = "已收款总额")
    private BigDecimal payedAmount;

    @ApiModelProperty(value = "销售明细列表")
    List<SalesOrderDetailDto> salesOrderDetailDtoList = Lists.newArrayList();

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "总数量")
    private BigDecimal totalQuantity;

    @ApiModelProperty(value = "总数量")
    public String getTotalQuantityStr() {
        return BigDecimalUtil.formatMoney(this.getTotalQuantity());
    }

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;



    @ApiModelProperty(value = "币种名称")
    private String currencyTypeName;


    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;



    @ApiModelProperty(value = "公司id")
    private Long companyId;



    @ApiModelProperty(value = "付款天数")
    private Integer payDay;



    @ApiModelProperty(value = "包装数量")
    private Integer packNumber;



    @ApiModelProperty(value = "公司信息")
    private CompanyDto companyDto;


    /**
    * 实体转dto
    *
    * @return
    */
    public SalesOrder convertTo() {
        return  new SalesOrderDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param salesOrder
    * @return
    */
    public static SalesOrderDto convertFrom(SalesOrder salesOrder) {

        SalesOrderDto salesOrderDto = new SalesOrderDtoConvert().reverse().convert(salesOrder);

        return salesOrderDto;

    }


    private static class SalesOrderDtoConvert extends  Converter<SalesOrderDto, SalesOrder> {


        @Override
        protected SalesOrder doForward(SalesOrderDto salesOrderDto) {
            SalesOrder salesOrder = new SalesOrder();
            BeanUtils.copyProperties(salesOrderDto, salesOrder);
            return salesOrder;
        }

        @Override
        protected SalesOrderDto doBackward(SalesOrder salesOrder) {
            SalesOrderDto salesOrderDto = new SalesOrderDto();
            BeanUtils.copyProperties(salesOrder, salesOrderDto);
            return salesOrderDto;
        }
    }
}
