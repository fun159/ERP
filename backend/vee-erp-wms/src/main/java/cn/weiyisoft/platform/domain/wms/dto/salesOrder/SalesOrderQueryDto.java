package cn.weiyisoft.platform.domain.wms.dto.salesOrder;

import cn.weiyisoft.platform.domain.wms.entity.SalesOrder;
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
* @date 2020-03-04
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SalesOrderQueryDto implements Serializable {


    @ApiModelProperty(value = "单号")
    private String orderSn;

    @ApiModelProperty(value = "销售员id")
    private Long userId;

    @ApiModelProperty(value = "销售员姓名")
    private String userName;

    @ApiModelProperty(value = "销售时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

    @ApiModelProperty(value = "销售时间开始(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTimeBegin;

    @ApiModelProperty(value = "销售时间结束 (格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTimeEnd;

    @ApiModelProperty(value = "关联合同id")
    private Long relateContractId;

    @ApiModelProperty(value = "关联合同名称")
    private String relateContractName;

    @ApiModelProperty(value = "客户id")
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

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;


    @ApiModelProperty(value = "创建月份(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createMonthTime;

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

    @ApiModelProperty(value = "单号/销售员姓名/客户名称")
    private String searchText;

    @ApiModelProperty("goodsSn")
    private String goodsSn;

    @ApiModelProperty("spuId")
    private String spuId;



    @ApiModelProperty(value = "是否老板级别（0：否，1：是）")
    private Integer isBoss;


    @ApiModelProperty(value = "当前用户id")
    private Long currentUserId;

    @ApiModelProperty("当前用户账号")
    private String currentUserName;


    @ApiModelProperty("是否查询有效状态的单据（0：否，1：是）")
    public Integer isValidateStatus;

    @ApiModelProperty(value = "币种id")
    private Long currencyTypeId;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangerate;

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    /**
    * 实体转dto
    *
    * @return
    */
    public SalesOrder convertTo() {
        return  new SalesOrderQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param salesOrder
    * @return
    */
    public static SalesOrderQueryDto convertFrom(SalesOrder salesOrder) {

        SalesOrderQueryDto salesOrderQueryDto = new SalesOrderQueryDtoConvert().reverse().convert(salesOrder);

        return salesOrderQueryDto;

    }


    private static class SalesOrderQueryDtoConvert extends  Converter<SalesOrderQueryDto, SalesOrder> {


        @Override
        protected SalesOrder doForward(SalesOrderQueryDto salesOrderQueryDto) {
            SalesOrder salesOrder = new SalesOrder();
            BeanUtils.copyProperties(salesOrderQueryDto, salesOrder);
            return salesOrder;
        }

        @Override
        protected SalesOrderQueryDto doBackward(SalesOrder salesOrder) {
            SalesOrderQueryDto salesOrderQueryDto = new SalesOrderQueryDto();
            BeanUtils.copyProperties(salesOrder, salesOrderQueryDto);
            return salesOrderQueryDto;
        }
    }
}
