package cn.weiyisoft.platform.domain.wms.dto.accountPayable;

import cn.weiyisoft.platform.domain.wms.entity.AccountPayable;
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
* @date 2020-03-19
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AccountPayableEditDto implements Serializable {
    @ApiModelProperty(value = "应付id")
    private Long id;

    @ApiModelProperty(value = "供应商id")
    private Long supplierId;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "采购员id")
    private Long purchaserId;

    @ApiModelProperty(value = "采购员")
    private String purchaserUserName;

    @ApiModelProperty(value = "负责人")
    private String contactUserName;

    @ApiModelProperty(value = "联系方式")
    private String contactPhone;

    @ApiModelProperty(value = "数期")
    private Integer periodMonths;

    @ApiModelProperty(value = "月初欠款")
    private BigDecimal openBalance;

    @ApiModelProperty(value = "月终欠款")
    private BigDecimal closeBalance;

    @ApiModelProperty(value = "本期采购")
    private BigDecimal purchaseAmount;

    @ApiModelProperty(value = "调账")
    private BigDecimal adjustAccount;

    @ApiModelProperty(value = "本期应付")
    private BigDecimal currentPayable;

    @ApiModelProperty(value = "2月内应付")
    private BigDecimal twoMonthPayable;

    @ApiModelProperty(value = "3月内应付")
    private BigDecimal threeMonthPayable;

    @ApiModelProperty(value = "超欠款期")
    private Integer overPeriodMonth;

    @ApiModelProperty(value = "账期(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp accountPeriod;

    @ApiModelProperty(value = "备注")
    private String remark;


    /**
    * 实体转dto
    *
    * @return
    */
    public AccountPayable convertTo() {
        return  new AccountPayableEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param accountPayable
    * @return
    */
    public static AccountPayableEditDto convertFrom(AccountPayable accountPayable) {

        AccountPayableEditDto accountPayableEditDto = new AccountPayableEditDtoConvert().reverse().convert(accountPayable);

        return accountPayableEditDto;

    }


    private static class AccountPayableEditDtoConvert extends  Converter<AccountPayableEditDto, AccountPayable> {


        @Override
        protected AccountPayable doForward(AccountPayableEditDto accountPayableEditDto) {
            AccountPayable accountPayable = new AccountPayable();
            BeanUtils.copyProperties(accountPayableEditDto, accountPayable);
            return accountPayable;
        }

        @Override
        protected AccountPayableEditDto doBackward(AccountPayable accountPayable) {
            AccountPayableEditDto accountPayableEditDto = new AccountPayableEditDto();
            BeanUtils.copyProperties(accountPayable, accountPayableEditDto);
            return accountPayableEditDto;
        }
    }
}