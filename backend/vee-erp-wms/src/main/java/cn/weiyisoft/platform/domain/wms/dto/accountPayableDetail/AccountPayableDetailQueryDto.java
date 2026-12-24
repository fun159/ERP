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

/**
* @author lai
* @date 2020-03-19
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AccountPayableDetailQueryDto implements Serializable {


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

    /**
    * 实体转dto
    *
    * @return
    */
    public AccountPayableDetail convertTo() {
        return  new AccountPayableDetailQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param accountPayableDetail
    * @return
    */
    public static AccountPayableDetailQueryDto convertFrom(AccountPayableDetail accountPayableDetail) {

        AccountPayableDetailQueryDto accountPayableDetailQueryDto = new AccountPayableDetailQueryDtoConvert().reverse().convert(accountPayableDetail);

        return accountPayableDetailQueryDto;

    }


    private static class AccountPayableDetailQueryDtoConvert extends  Converter<AccountPayableDetailQueryDto, AccountPayableDetail> {


        @Override
        protected AccountPayableDetail doForward(AccountPayableDetailQueryDto accountPayableDetailQueryDto) {
            AccountPayableDetail accountPayableDetail = new AccountPayableDetail();
            BeanUtils.copyProperties(accountPayableDetailQueryDto, accountPayableDetail);
            return accountPayableDetail;
        }

        @Override
        protected AccountPayableDetailQueryDto doBackward(AccountPayableDetail accountPayableDetail) {
            AccountPayableDetailQueryDto accountPayableDetailQueryDto = new AccountPayableDetailQueryDto();
            BeanUtils.copyProperties(accountPayableDetail, accountPayableDetailQueryDto);
            return accountPayableDetailQueryDto;
        }
    }
}