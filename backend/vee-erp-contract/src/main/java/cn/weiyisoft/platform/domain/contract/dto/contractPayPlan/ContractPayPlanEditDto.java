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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-27
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ContractPayPlanEditDto implements Serializable {


    @NotBlank(message = "计划名称不允许为空")
    @ApiModelProperty(value = "计划名称", required = true)
    private String name;

    @ApiModelProperty(value = "结算比例")
    private BigDecimal settlementRate;

    @ApiModelProperty(value = "结算金额")
    private BigDecimal settlementAmount;

    @NotNull(message = "收付方式不允许为空")
    @ApiModelProperty(value = "收付方式(0：收款，1：付款)", required = true)
    private Integer payType;

    @ApiModelProperty(value = "结算日期")
    private Timestamp settlementTime;

    @ApiModelProperty(value = "结算方式（0：现金，1：银行卡）")
    private Integer settlementType;


    /**
    * 实体转dto
    *
    * @return
    */
    public ContractPayPlan convertTo() {
        return  new ContractPayPlanEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contractPayPlan
    * @return
    */
    public static ContractPayPlanEditDto convertFrom(ContractPayPlan contractPayPlan) {

        ContractPayPlanEditDto contractPayPlanEditDto = new ContractPayPlanEditDtoConvert().reverse().convert(contractPayPlan);

        return contractPayPlanEditDto;

    }


    private static class ContractPayPlanEditDtoConvert extends  Converter<ContractPayPlanEditDto, ContractPayPlan> {


        @Override
        protected ContractPayPlan doForward(ContractPayPlanEditDto contractPayPlanEditDto) {
            ContractPayPlan contractPayPlan = new ContractPayPlan();
            BeanUtils.copyProperties(contractPayPlanEditDto, contractPayPlan);
            return contractPayPlan;
        }

        @Override
        protected ContractPayPlanEditDto doBackward(ContractPayPlan contractPayPlan) {
            ContractPayPlanEditDto contractPayPlanEditDto = new ContractPayPlanEditDto();
            BeanUtils.copyProperties(contractPayPlan, contractPayPlanEditDto);
            return contractPayPlanEditDto;
        }
    }
}