package cn.weiyisoft.platform.domain.contract.dto.contract;

import cn.weiyisoft.platform.domain.contract.dto.contractPayPlan.ContractPayPlanEditDto;
import cn.weiyisoft.platform.domain.contract.entity.Contract;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentEditDto;
import com.google.common.collect.Lists;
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
import java.util.List;

import org.springframework.beans.BeanUtils;

import javax.validation.Valid;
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
public class ContractEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @NotBlank(message = "合同编号不允许为空")
    @ApiModelProperty(value = "合同编号", required = true)
    private String contractSn;

    @NotBlank(message = "合同名称不允许为空")
    @ApiModelProperty(value = "合同名称", required = true)
    private String name;

    @NotNull(message = "合同类别不允许为空")
    @ApiModelProperty(value = "合同类别", required = true)
    private Integer type;

    @NotNull(message = "合同总金额不允许为空")
    @ApiModelProperty(value = "合同总金额", required = true)
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "已收款金额")
    private BigDecimal payedAmount;


    @ApiModelProperty(value = "负责部门id")
    private List<Long> deptIds;

    @NotNull(message = "负责人id不允许为空")
    @ApiModelProperty(value = "负责人id", required = true)
    private Long userId;

    @ApiModelProperty(value = "负责人")
    private String userName;

    @NotBlank(message = "合同甲方不允许为空")
    @ApiModelProperty(value = "合同甲方", required = true)
    private String partya;

    @NotBlank(message = "合同乙方不允许为空")
    @ApiModelProperty(value = "合同乙方", required = true)
    private String partyb;

    @ApiModelProperty(value = "甲方负责人")
    private String partyaManager;

    @ApiModelProperty(value = "甲方联系电话")
    private String partyaPhone;

    @ApiModelProperty(value = "乙方负责人")
    private String partybManager;

    @ApiModelProperty(value = "乙方联系电话")
    private String partybPhome;

    @ApiModelProperty(value = "收款期限")
    private String receiveDeadline;

    @NotNull(message = "签定时间不允许为空")
    @ApiModelProperty(value = "签定时间", required = true)
    private Timestamp signTime;

    @ApiModelProperty(value = "合同内容")
    private String contractContent;

    @ApiModelProperty(value = "联系电话")
    private String phone;

    @NotNull(message = "状态不允许为空")
    @ApiModelProperty(value = "状态", required = true)
    private Integer status;


    @ApiModelProperty(value = "付款计划列表")
    List<ContractPayPlanEditDto> contractPayPlanEditDtos = Lists.newArrayList();


    @Valid
    @ApiModelProperty(value = "附件列表")
    List<AttachmentEditDto> attachmentList;

    /**
    * 实体转dto
    *
    * @return
    */
    public Contract convertTo() {
        return  new ContractEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contract
    * @return
    */
    public static ContractEditDto convertFrom(Contract contract) {

        ContractEditDto contractEditDto = new ContractEditDtoConvert().reverse().convert(contract);

        return contractEditDto;

    }


    private static class ContractEditDtoConvert extends  Converter<ContractEditDto, Contract> {


        @Override
        protected Contract doForward(ContractEditDto contractEditDto) {
            Contract contract = new Contract();
            BeanUtils.copyProperties(contractEditDto, contract);
            return contract;
        }

        @Override
        protected ContractEditDto doBackward(Contract contract) {
            ContractEditDto contractEditDto = new ContractEditDto();
            BeanUtils.copyProperties(contract, contractEditDto);
            return contractEditDto;
        }
    }
}
