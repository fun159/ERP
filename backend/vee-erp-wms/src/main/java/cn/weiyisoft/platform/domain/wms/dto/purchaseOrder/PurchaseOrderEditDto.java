package cn.weiyisoft.platform.domain.wms.dto.purchaseOrder;

import cn.weiyisoft.platform.domain.wms.dto.purchaseDetail.PurchaseDetailEditDto;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import com.google.common.collect.Lists;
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
import java.util.List;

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
public class PurchaseOrderEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "单号不允许为空")
    @ApiModelProperty(value = "单号", required = true)
    private String orderSn;

    @NotNull(message = "请选择采购员")
    @ApiModelProperty(value = "采购员id")
    private Long userId;

    @ApiModelProperty(value = "采购员姓名")
    private String userName;

    @ApiModelProperty(value = "批次号")
    private String batchSn;

    @ApiModelProperty(value = "采购时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

    @NotNull(message = "请选择供应商")
    @ApiModelProperty(value = "供应商id")
    private Long supplierId;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "采购明细单列表")
    private List<PurchaseDetailEditDto> purchaseDetailEditDtoList = Lists.newArrayList();


    /**
    * 实体转dto
    *
    * @return
    */
    public PurchaseOrder convertTo() {
        return  new PurchaseOrderEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param purchaseOrder
    * @return
    */
    public static PurchaseOrderEditDto convertFrom(PurchaseOrder purchaseOrder) {

        PurchaseOrderEditDto purchaseOrderEditDto = new PurchaseOrderEditDtoConvert().reverse().convert(purchaseOrder);

        return purchaseOrderEditDto;

    }


    private static class PurchaseOrderEditDtoConvert extends  Converter<PurchaseOrderEditDto, PurchaseOrder> {


        @Override
        protected PurchaseOrder doForward(PurchaseOrderEditDto purchaseOrderEditDto) {
            PurchaseOrder purchaseOrder = new PurchaseOrder();
            BeanUtils.copyProperties(purchaseOrderEditDto, purchaseOrder);
            return purchaseOrder;
        }

        @Override
        protected PurchaseOrderEditDto doBackward(PurchaseOrder purchaseOrder) {
            PurchaseOrderEditDto purchaseOrderEditDto = new PurchaseOrderEditDto();
            BeanUtils.copyProperties(purchaseOrder, purchaseOrderEditDto);
            return purchaseOrderEditDto;
        }
    }
}
