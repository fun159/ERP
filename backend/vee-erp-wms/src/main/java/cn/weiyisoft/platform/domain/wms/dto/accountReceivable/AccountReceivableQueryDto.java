package cn.weiyisoft.platform.domain.wms.dto.accountReceivable;

import cn.weiyisoft.platform.domain.wms.entity.AccountReceivable;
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
* @date 2020-03-18
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AccountReceivableQueryDto implements Serializable {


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

    @ApiModelProperty(value = "数期(天)")
    private Integer perioDays;

    @ApiModelProperty(value = "月初欠款")
    private BigDecimal openBalance;

    @ApiModelProperty(value = "月终欠款")
    private BigDecimal closeBalance;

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
    public AccountReceivable convertTo() {
        return  new AccountReceivableQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param accountReceivable
    * @return
    */
    public static AccountReceivableQueryDto convertFrom(AccountReceivable accountReceivable) {

        AccountReceivableQueryDto accountReceivableQueryDto = new AccountReceivableQueryDtoConvert().reverse().convert(accountReceivable);

        return accountReceivableQueryDto;

    }


    private static class AccountReceivableQueryDtoConvert extends  Converter<AccountReceivableQueryDto, AccountReceivable> {


        @Override
        protected AccountReceivable doForward(AccountReceivableQueryDto accountReceivableQueryDto) {
            AccountReceivable accountReceivable = new AccountReceivable();
            BeanUtils.copyProperties(accountReceivableQueryDto, accountReceivable);
            return accountReceivable;
        }

        @Override
        protected AccountReceivableQueryDto doBackward(AccountReceivable accountReceivable) {
            AccountReceivableQueryDto accountReceivableQueryDto = new AccountReceivableQueryDto();
            BeanUtils.copyProperties(accountReceivable, accountReceivableQueryDto);
            return accountReceivableQueryDto;
        }
    }
}