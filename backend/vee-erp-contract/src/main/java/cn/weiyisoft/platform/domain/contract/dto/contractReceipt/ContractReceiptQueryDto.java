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

/**
* @author lai
* @date 2020-02-27
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ContractReceiptQueryDto implements Serializable {


    @ApiModelProperty(value = "合同id")
    private Long contractId;

    @ApiModelProperty(value = "合同编号")
    private String contractSn;

    @ApiModelProperty(value = "本次收款金额")
    private BigDecimal receiveAmount;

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
    public ContractReceipt convertTo() {
        return  new ContractReceiptQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contractReceipt
    * @return
    */
    public static ContractReceiptQueryDto convertFrom(ContractReceipt contractReceipt) {

        ContractReceiptQueryDto contractReceiptQueryDto = new ContractReceiptQueryDtoConvert().reverse().convert(contractReceipt);

        return contractReceiptQueryDto;

    }


    private static class ContractReceiptQueryDtoConvert extends  Converter<ContractReceiptQueryDto, ContractReceipt> {


        @Override
        protected ContractReceipt doForward(ContractReceiptQueryDto contractReceiptQueryDto) {
            ContractReceipt contractReceipt = new ContractReceipt();
            BeanUtils.copyProperties(contractReceiptQueryDto, contractReceipt);
            return contractReceipt;
        }

        @Override
        protected ContractReceiptQueryDto doBackward(ContractReceipt contractReceipt) {
            ContractReceiptQueryDto contractReceiptQueryDto = new ContractReceiptQueryDto();
            BeanUtils.copyProperties(contractReceipt, contractReceiptQueryDto);
            return contractReceiptQueryDto;
        }
    }
}