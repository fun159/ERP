package cn.weiyisoft.platform.domain.contract.dto.contractPayPlan;

import cn.weiyisoft.platform.domain.contract.entity.ContractPayPlan;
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
* @date 2020-02-27
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ContractPayPlanQueryDto implements Serializable {


    @ApiModelProperty(value = "合同id")
    private Long contractId;

    @ApiModelProperty(value = "合同编号")
    private String contractSn;

    @ApiModelProperty(value = "计划名称")
    private String name;

    @ApiModelProperty(value = "结算比例")
    private BigDecimal settlementRate;

    @ApiModelProperty(value = "结算金额")
    private BigDecimal settlementAmount;

    @ApiModelProperty(value = "收付方式(0：收款，1：付款)")
    private Integer payType;

    @ApiModelProperty(value = "结算日期")
    private Timestamp settlementTime;

    @ApiModelProperty(value = "结算方式（0：现金，1：银行卡）")
    private Integer settlementType;

    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public ContractPayPlan convertTo() {
        return  new ContractPayPlanQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contractPayPlan
    * @return
    */
    public static ContractPayPlanQueryDto convertFrom(ContractPayPlan contractPayPlan) {

        ContractPayPlanQueryDto contractPayPlanQueryDto = new ContractPayPlanQueryDtoConvert().reverse().convert(contractPayPlan);

        return contractPayPlanQueryDto;

    }


    private static class ContractPayPlanQueryDtoConvert extends  Converter<ContractPayPlanQueryDto, ContractPayPlan> {


        @Override
        protected ContractPayPlan doForward(ContractPayPlanQueryDto contractPayPlanQueryDto) {
            ContractPayPlan contractPayPlan = new ContractPayPlan();
            BeanUtils.copyProperties(contractPayPlanQueryDto, contractPayPlan);
            return contractPayPlan;
        }

        @Override
        protected ContractPayPlanQueryDto doBackward(ContractPayPlan contractPayPlan) {
            ContractPayPlanQueryDto contractPayPlanQueryDto = new ContractPayPlanQueryDto();
            BeanUtils.copyProperties(contractPayPlan, contractPayPlanQueryDto);
            return contractPayPlanQueryDto;
        }
    }
}