package cn.weiyisoft.platform.domain.wms.dto.accountPayableDetail;

import cn.weiyisoft.platform.domain.wms.entity.AccountPayableDetail;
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
public class AccountPayableDetailEditDto implements Serializable {
    @ApiModelProperty(value = "应付明细id")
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

    @ApiModelProperty(value = "订单编号")
    private String orderSn;

    @ApiModelProperty(value = "订单日期(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp orderDateTime;

    @ApiModelProperty(value = "付款日期(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp payableDateTime;

    @ApiModelProperty(value = "数期(天)")
    private Integer periodMonths;

    @ApiModelProperty(value = "本期采购")
    private BigDecimal purchaseAmount;

    @ApiModelProperty(value = "调账")
    private BigDecimal adjustAccount;

    @ApiModelProperty(value = "本期应付")
    private BigDecimal currentPayable;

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
    public AccountPayableDetail convertTo() {
        return  new AccountPayableDetailEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param accountPayableDetail
    * @return
    */
    public static AccountPayableDetailEditDto convertFrom(AccountPayableDetail accountPayableDetail) {

        AccountPayableDetailEditDto accountPayableDetailEditDto = new AccountPayableDetailEditDtoConvert().reverse().convert(accountPayableDetail);

        return accountPayableDetailEditDto;

    }


    private static class AccountPayableDetailEditDtoConvert extends  Converter<AccountPayableDetailEditDto, AccountPayableDetail> {


        @Override
        protected AccountPayableDetail doForward(AccountPayableDetailEditDto accountPayableDetailEditDto) {
            AccountPayableDetail accountPayableDetail = new AccountPayableDetail();
            BeanUtils.copyProperties(accountPayableDetailEditDto, accountPayableDetail);
            return accountPayableDetail;
        }

        @Override
        protected AccountPayableDetailEditDto doBackward(AccountPayableDetail accountPayableDetail) {
            AccountPayableDetailEditDto accountPayableDetailEditDto = new AccountPayableDetailEditDto();
            BeanUtils.copyProperties(accountPayableDetail, accountPayableDetailEditDto);
            return accountPayableDetailEditDto;
        }
    }
}