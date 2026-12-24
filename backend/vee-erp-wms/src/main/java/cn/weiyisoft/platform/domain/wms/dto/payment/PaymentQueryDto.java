package cn.weiyisoft.platform.domain.wms.dto.payment;

import cn.weiyisoft.platform.domain.wms.entity.Payment;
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
* @date 2020-03-06
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PaymentQueryDto implements Serializable {


    @ApiModelProperty(value = "业务单id")
    private Long relateId;

    @ApiModelProperty(value = "业务单号")
    private String relateOrderSn;

    @ApiModelProperty(value = "业务单类型")
    private Integer relateType;

    @ApiModelProperty(value = "资金账户id")
    private Long accountId;

    @ApiModelProperty(value = "资金账户名称")
    private String accountName;

    @ApiModelProperty(value = "支出金额")
    private BigDecimal occurAmount;

    @ApiModelProperty(value = "支出时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp occurTime;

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
    public Payment convertTo() {
        return  new PaymentQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param payment
    * @return
    */
    public static PaymentQueryDto convertFrom(Payment payment) {

        PaymentQueryDto paymentQueryDto = new PaymentQueryDtoConvert().reverse().convert(payment);

        return paymentQueryDto;

    }


    private static class PaymentQueryDtoConvert extends  Converter<PaymentQueryDto, Payment> {


        @Override
        protected Payment doForward(PaymentQueryDto paymentQueryDto) {
            Payment payment = new Payment();
            BeanUtils.copyProperties(paymentQueryDto, payment);
            return payment;
        }

        @Override
        protected PaymentQueryDto doBackward(Payment payment) {
            PaymentQueryDto paymentQueryDto = new PaymentQueryDto();
            BeanUtils.copyProperties(payment, paymentQueryDto);
            return paymentQueryDto;
        }
    }
}