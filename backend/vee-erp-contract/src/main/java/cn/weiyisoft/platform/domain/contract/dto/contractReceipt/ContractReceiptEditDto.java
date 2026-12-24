package cn.weiyisoft.platform.domain.contract.dto.contractReceipt;

import cn.weiyisoft.platform.domain.contract.entity.ContractReceipt;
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
public class ContractReceiptEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotNull(message = "合同id不允许为空")
    @ApiModelProperty(value = "合同id", required = true)
    private Long contractId;

    @NotBlank(message = "合同编号不允许为空")
    @ApiModelProperty(value = "合同编号", required = true)
    private String contractSn;

    @NotNull(message = "本次收款金额不允许为空")
    @ApiModelProperty(value = "本次收款金额", required = true)
    private BigDecimal receiveAmount;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    /**
    * 实体转dto
    *
    * @return
    */
    public ContractReceipt convertTo() {
        return  new ContractReceiptEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contractReceipt
    * @return
    */
    public static ContractReceiptEditDto convertFrom(ContractReceipt contractReceipt) {

        ContractReceiptEditDto contractReceiptEditDto = new ContractReceiptEditDtoConvert().reverse().convert(contractReceipt);

        return contractReceiptEditDto;

    }


    private static class ContractReceiptEditDtoConvert extends  Converter<ContractReceiptEditDto, ContractReceipt> {


        @Override
        protected ContractReceipt doForward(ContractReceiptEditDto contractReceiptEditDto) {
            ContractReceipt contractReceipt = new ContractReceipt();
            BeanUtils.copyProperties(contractReceiptEditDto, contractReceipt);
            return contractReceipt;
        }

        @Override
        protected ContractReceiptEditDto doBackward(ContractReceipt contractReceipt) {
            ContractReceiptEditDto contractReceiptEditDto = new ContractReceiptEditDto();
            BeanUtils.copyProperties(contractReceipt, contractReceiptEditDto);
            return contractReceiptEditDto;
        }
    }
}