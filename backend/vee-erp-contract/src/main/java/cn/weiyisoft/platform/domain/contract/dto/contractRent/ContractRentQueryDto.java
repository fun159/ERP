package cn.weiyisoft.platform.domain.contract.dto.contractRent;

import cn.weiyisoft.platform.domain.contract.entity.ContractRent;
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
* @date 2020-05-22
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ContractRentQueryDto implements Serializable {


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

    @ApiModelProperty(value = "搜索关键字（名称/合同）")
    private String searchText;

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
        return  new ContractRentQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contractRent
    * @return
    */
    public static ContractRentQueryDto convertFrom(ContractRent contractRent) {

        ContractRentQueryDto contractRentQueryDto = new ContractRentQueryDtoConvert().reverse().convert(contractRent);

        return contractRentQueryDto;

    }


    private static class ContractRentQueryDtoConvert extends  Converter<ContractRentQueryDto, ContractRent> {


        @Override
        protected ContractRent doForward(ContractRentQueryDto contractRentQueryDto) {
            ContractRent contractRent = new ContractRent();
            BeanUtils.copyProperties(contractRentQueryDto, contractRent);
            return contractRent;
        }

        @Override
        protected ContractRentQueryDto doBackward(ContractRent contractRent) {
            ContractRentQueryDto contractRentQueryDto = new ContractRentQueryDto();
            BeanUtils.copyProperties(contractRent, contractRentQueryDto);
            return contractRentQueryDto;
        }
    }
}
