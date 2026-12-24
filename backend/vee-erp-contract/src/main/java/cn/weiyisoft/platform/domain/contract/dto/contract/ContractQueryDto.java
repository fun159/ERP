package cn.weiyisoft.platform.domain.contract.dto.contract;

import cn.weiyisoft.platform.domain.contract.entity.Contract;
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
public class ContractQueryDto implements Serializable {


    @ApiModelProperty(value = "合同编号")
    private String contractSn;

    @ApiModelProperty(value = "合同名称")
    private String name;

    @ApiModelProperty(value = "合同类别")
    private Integer type;

    @ApiModelProperty(value = "合同总金额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "已收款金额")
    private BigDecimal payedAmount;

    @ApiModelProperty(value = "未收款金额")
    private BigDecimal shouldPayAmount;

    @ApiModelProperty(value = "负责部门id")
    private Long deptId;

    @ApiModelProperty(value = "负责部门名称")
    private String deptName;

    @ApiModelProperty(value = "负责人id")
    private Long userId;

    @ApiModelProperty(value = "负责人")
    private String userName;

    @ApiModelProperty(value = "合同甲方")
    private String partya;

    @ApiModelProperty(value = "合同乙方")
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

    @ApiModelProperty(value = "签定时间")
    private Timestamp signTime;

    @ApiModelProperty(value = "合同内容")
    private String contractContent;

    @ApiModelProperty(value = "联系电话")
    private String phone;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "首字母拼音")
    private String firstPinyin;

    @ApiModelProperty(value = "全拼音")
    private String fullPinyin;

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

    @ApiModelProperty(value = "创建部门")
    private String deptId2;

    /**
    * 实体转dto
    *
    * @return
    */
    public Contract convertTo() {
        return  new ContractQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param contract
    * @return
    */
    public static ContractQueryDto convertFrom(Contract contract) {

        ContractQueryDto contractQueryDto = new ContractQueryDtoConvert().reverse().convert(contract);

        return contractQueryDto;

    }


    private static class ContractQueryDtoConvert extends  Converter<ContractQueryDto, Contract> {


        @Override
        protected Contract doForward(ContractQueryDto contractQueryDto) {
            Contract contract = new Contract();
            BeanUtils.copyProperties(contractQueryDto, contract);
            return contract;
        }

        @Override
        protected ContractQueryDto doBackward(Contract contract) {
            ContractQueryDto contractQueryDto = new ContractQueryDto();
            BeanUtils.copyProperties(contract, contractQueryDto);
            return contractQueryDto;
        }
    }
}