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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-03-06
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PaymentEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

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


    /**
    * 实体转dto
    *
    * @return
    */
    public Payment convertTo() {
        return  new PaymentEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param payment
    * @return
    */
    public static PaymentEditDto convertFrom(Payment payment) {

        PaymentEditDto paymentEditDto = new PaymentEditDtoConvert().reverse().convert(payment);

        return paymentEditDto;

    }


    private static class PaymentEditDtoConvert extends  Converter<PaymentEditDto, Payment> {


        @Override
        protected Payment doForward(PaymentEditDto paymentEditDto) {
            Payment payment = new Payment();
            BeanUtils.copyProperties(paymentEditDto, payment);
            return payment;
        }

        @Override
        protected PaymentEditDto doBackward(Payment payment) {
            PaymentEditDto paymentEditDto = new PaymentEditDto();
            BeanUtils.copyProperties(payment, paymentEditDto);
            return paymentEditDto;
        }
    }
}