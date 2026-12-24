package cn.weiyisoft.platform.domain.wms.dto.purchaseOrder;

import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;

import java.math.BigDecimal;
import java.sql.Timestamp;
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
public class PurchaseOrderQueryDto implements Serializable {


    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "采购员id")
    private Long userId;

    @ApiModelProperty(value = "采购员姓名")
    private String userName;

    @ApiModelProperty(value = "采购时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

    @ApiModelProperty(value = "采购时间开始(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTimeBegin;

    @ApiModelProperty(value = "采购时间结束 (格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTimeEnd;

    @ApiModelProperty(value = "供应商id")
    private Long supplierId;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "付款状态")
    private Integer paymentStatus;

    @ApiModelProperty(value = "入库状态")
    private Integer inboundStatus;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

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

    @ApiModelProperty(value = "创建部门")
    private Long deptId;


    @ApiModelProperty(value = "供应商、开单员、品名、货号")
    private String searchText;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    /**
    * 实体转dto
    *
    * @return
    */
    public PurchaseOrder convertTo() {
        return  new PurchaseOrderQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param purchaseOrder
    * @return
    */
    public static PurchaseOrderQueryDto convertFrom(PurchaseOrder purchaseOrder) {

        PurchaseOrderQueryDto purchaseOrderQueryDto = new PurchaseOrderQueryDtoConvert().reverse().convert(purchaseOrder);

        return purchaseOrderQueryDto;

    }


    private static class PurchaseOrderQueryDtoConvert extends  Converter<PurchaseOrderQueryDto, PurchaseOrder> {


        @Override
        protected PurchaseOrder doForward(PurchaseOrderQueryDto purchaseOrderQueryDto) {
            PurchaseOrder purchaseOrder = new PurchaseOrder();
            BeanUtils.copyProperties(purchaseOrderQueryDto, purchaseOrder);
            return purchaseOrder;
        }

        @Override
        protected PurchaseOrderQueryDto doBackward(PurchaseOrder purchaseOrder) {
            PurchaseOrderQueryDto purchaseOrderQueryDto = new PurchaseOrderQueryDto();
            BeanUtils.copyProperties(purchaseOrder, purchaseOrderQueryDto);
            return purchaseOrderQueryDto;
        }
    }
}
