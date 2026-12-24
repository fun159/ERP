package cn.weiyisoft.platform.domain.contract.dto.contractRent;

import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentEditDto;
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
* @date 2020-05-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ContractRentEditDto implements Serializable {
    @ApiModelProperty(value = "租金管理id")
    private Long id;

    @NotNull(message = "合同id不允许为空")
    @ApiModelProperty(value = "合同id", required = true)
    private Long contractId;

    @NotBlank(message = "合同名称不允许为空")
    @ApiModelProperty(value = "合同名称", required = true)
    private String contractName;

    @NotNull(message = "年份不允许为空")
    @ApiModelProperty(value = "年份", required = true)
    private Integer year;

    @NotNull(message = "月份不允许为空")
    @ApiModelProperty(value = "月份", required = true)
    private Integer month;

    @NotBlank(message = "名称不允许为空")
    @ApiModelProperty(value = "名称", required = true)
    private String name;

    @NotNull(message = "租金不允许为空")
    @ApiModelProperty(value = "租金", required = true)
    private BigDecimal rentAmount;

    @ApiModelProperty(value = "水费")
    private BigDecimal warterFee;

    @ApiModelProperty(value = "电费")
    private BigDecimal electricityFee;

    @NotNull(message = "缴费日期不允许为空")
    @ApiModelProperty(value = "日期(格式：yyyy-MM-dd HH:mm:ss)", required = true)
    private Timestamp payTime;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "热水费")
    private BigDecimal hotWaterFee;


    @ApiModelProperty(value = "税费")
    private BigDecimal taxFee;

    @ApiModelProperty(value = "物业管理费")
    private BigDecimal managerFee;


    @Valid
    @ApiModelProperty(value = "附件列表")
    List<AttachmentEditDto> attachmentList;

    @ApiModelProperty(value = "其他费用")
    private BigDecimal otherFee;

    @ApiModelProperty(value = "合计")
    private BigDecimal total;


    /**
    * 实体转dto
    *
    * @return
    */
    public ContractRent convertTo() {
        return  new ContractRentEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contractRent
    * @return
    */
    public static ContractRentEditDto convertFrom(ContractRent contractRent) {

        ContractRentEditDto contractRentEditDto = new ContractRentEditDtoConvert().reverse().convert(contractRent);

        return contractRentEditDto;

    }


    private static class ContractRentEditDtoConvert extends  Converter<ContractRentEditDto, ContractRent> {


        @Override
        protected ContractRent doForward(ContractRentEditDto contractRentEditDto) {
            ContractRent contractRent = new ContractRent();
            BeanUtils.copyProperties(contractRentEditDto, contractRent);
            return contractRent;
        }

        @Override
        protected ContractRentEditDto doBackward(ContractRent contractRent) {
            ContractRentEditDto contractRentEditDto = new ContractRentEditDto();
            BeanUtils.copyProperties(contractRent, contractRentEditDto);
            return contractRentEditDto;
        }
    }
}
