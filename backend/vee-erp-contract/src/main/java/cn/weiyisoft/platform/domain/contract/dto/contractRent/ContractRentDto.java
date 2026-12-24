package cn.weiyisoft.platform.domain.contract.dto.contractRent;

import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
import cn.weiyisoft.platform.domain.sys.dto.attachment.AttachmentDto;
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

import javax.persistence.Column;


/**
* @author lai
* @date 2020-05-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ContractRentDto implements Serializable {

    @ApiModelProperty(value = "租金管理id")
    private Long id;

    @ApiModelProperty(value = "合同id")
    private Long contractId;

    @ApiModelProperty(value = "合同名称")
    private String contractName;

    @ApiModelProperty(value = "年份")
    private Integer year;

    @ApiModelProperty(value = "月份")
    private Integer month;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "租金")
    private BigDecimal rentAmount;

    @ApiModelProperty(value = "水费")
    private BigDecimal warterFee;

    @ApiModelProperty(value = "电费")
    private BigDecimal electricityFee;

    @ApiModelProperty(value = "日期(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp payTime;

    @ApiModelProperty(value = "备注")
    private String remark;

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

    @ApiModelProperty(value = "热水费")
    private BigDecimal hotWaterFee;


    @ApiModelProperty(value = "税费")
    private BigDecimal taxFee;

    @ApiModelProperty(value = "物业管理费")
    private BigDecimal managerFee;


    @ApiModelProperty(value = "附件列表")
    List<AttachmentDto> attachmentDtoList = Lists.newArrayList();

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
        return  new ContractRentDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contractRent
    * @return
    */
    public static ContractRentDto convertFrom(ContractRent contractRent) {

        ContractRentDto contractRentDto = new ContractRentDtoConvert().reverse().convert(contractRent);

        return contractRentDto;

    }


    private static class ContractRentDtoConvert extends  Converter<ContractRentDto, ContractRent> {


        @Override
        protected ContractRent doForward(ContractRentDto contractRentDto) {
            ContractRent contractRent = new ContractRent();
            BeanUtils.copyProperties(contractRentDto, contractRent);
            return contractRent;
        }

        @Override
        protected ContractRentDto doBackward(ContractRent contractRent) {
            ContractRentDto contractRentDto = new ContractRentDto();
            BeanUtils.copyProperties(contractRent, contractRentDto);
            return contractRentDto;
        }
    }
}
