package cn.weiyisoft.platform.domain.wms.dto.accountReceivableDetail;

import cn.weiyisoft.platform.domain.wms.entity.AccountReceivableDetail;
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
* @date 2020-03-18
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AccountReceivableDetailEditDto implements Serializable {
    @ApiModelProperty(value = "应收明细id")
    private Long id;

    @ApiModelProperty(value = "客户id")
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "业务员id")
    private Long salesId;

    @ApiModelProperty(value = "业务员")
    private String salesUserName;

    @ApiModelProperty(value = "负责人")
    private String contactUserName;

    @ApiModelProperty(value = "联系方式")
    private String contactPhone;

    @ApiModelProperty(value = "订单编号")
    private String orderSn;

    @ApiModelProperty(value = "订单日期(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp orderDateTime;

    @ApiModelProperty(value = "应收日期(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp receivableDateTime;

    @ApiModelProperty(value = "数期(天)")
    private Integer perioDays;

    @ApiModelProperty(value = "本期销货")
    private BigDecimal salesAmount;

    @ApiModelProperty(value = "调账")
    private BigDecimal adjustAccount;

    @ApiModelProperty(value = "剩余额度")
    private BigDecimal remainAmount;

    @ApiModelProperty(value = "超欠款期")
    private Integer overPeriodDays;

    @ApiModelProperty(value = "账期(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp accountPeriod;

    @ApiModelProperty(value = "本期收款")
    private BigDecimal currentReceive;

    @ApiModelProperty(value = "备注")
    private String remark;


    /**
    * 实体转dto
    *
    * @return
    */
    public AccountReceivableDetail convertTo() {
        return  new AccountReceivableDetailEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param accountReceivableDetail
    * @return
    */
    public static AccountReceivableDetailEditDto convertFrom(AccountReceivableDetail accountReceivableDetail) {

        AccountReceivableDetailEditDto accountReceivableDetailEditDto = new AccountReceivableDetailEditDtoConvert().reverse().convert(accountReceivableDetail);

        return accountReceivableDetailEditDto;

    }


    private static class AccountReceivableDetailEditDtoConvert extends  Converter<AccountReceivableDetailEditDto, AccountReceivableDetail> {


        @Override
        protected AccountReceivableDetail doForward(AccountReceivableDetailEditDto accountReceivableDetailEditDto) {
            AccountReceivableDetail accountReceivableDetail = new AccountReceivableDetail();
            BeanUtils.copyProperties(accountReceivableDetailEditDto, accountReceivableDetail);
            return accountReceivableDetail;
        }

        @Override
        protected AccountReceivableDetailEditDto doBackward(AccountReceivableDetail accountReceivableDetail) {
            AccountReceivableDetailEditDto accountReceivableDetailEditDto = new AccountReceivableDetailEditDto();
            BeanUtils.copyProperties(accountReceivableDetail, accountReceivableDetailEditDto);
            return accountReceivableDetailEditDto;
        }
    }
}