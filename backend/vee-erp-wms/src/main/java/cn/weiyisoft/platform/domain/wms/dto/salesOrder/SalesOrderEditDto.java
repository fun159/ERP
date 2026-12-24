package cn.weiyisoft.platform.domain.wms.dto.salesOrder;

import cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail.SalesOrderDetailEditDto;
import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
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

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-04
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SalesOrderEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "单号", required = true)
    private String orderSn;

    @ApiModelProperty(value = "销售员id", required = true)
    private Long userId;

    @ApiModelProperty(value = "销售员姓名")
    private String userName;

    @ApiModelProperty(value = "销售时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

    @ApiModelProperty(value = "关联合同id")
    private Long relateContractId;

    @ApiModelProperty(value = "关联合同名称")
    private String relateContractName;

    @NotNull(message = "客户id不允许为空")
    @ApiModelProperty(value = "客户id", required = true)
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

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


    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "销售明细列表")
    @Valid
    private List<SalesOrderDetailEditDto> salesOrderDetailEditDtoList = Lists.newArrayList();

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    @ApiModelProperty(value = "公司id")
    private Long companyId;



    @ApiModelProperty(value = "付款天数")
    private Integer payDay;



    @ApiModelProperty(value = "包装数量")
    private Integer packNumber;



    /**
    * 实体转dto
    *
    * @return
    */
    public SalesOrder convertTo() {
        return  new SalesOrderEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param salesOrder
    * @return
    */
    public static SalesOrderEditDto convertFrom(SalesOrder salesOrder) {

        SalesOrderEditDto salesOrderEditDto = new SalesOrderEditDtoConvert().reverse().convert(salesOrder);

        return salesOrderEditDto;

    }


    private static class SalesOrderEditDtoConvert extends  Converter<SalesOrderEditDto, SalesOrder> {


        @Override
        protected SalesOrder doForward(SalesOrderEditDto salesOrderEditDto) {
            SalesOrder salesOrder = new SalesOrder();
            BeanUtils.copyProperties(salesOrderEditDto, salesOrder);
            return salesOrder;
        }

        @Override
        protected SalesOrderEditDto doBackward(SalesOrder salesOrder) {
            SalesOrderEditDto salesOrderEditDto = new SalesOrderEditDto();
            BeanUtils.copyProperties(salesOrder, salesOrderEditDto);
            return salesOrderEditDto;
        }
    }
}
