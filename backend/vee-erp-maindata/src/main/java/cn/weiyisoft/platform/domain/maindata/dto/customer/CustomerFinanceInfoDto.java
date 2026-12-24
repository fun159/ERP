package cn.weiyisoft.platform.domain.maindata.dto.customer;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.maindata.entity.Customer;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-18
*/
@Data
@ApiModel
public class CustomerFinanceInfoDto implements Serializable {

    @ApiModelProperty(value = "应收")
    private BigDecimal shouldPay;

    @ApiModelProperty(value = "累计销售")
    private BigDecimal totalOrderAmount;


    @ApiModelProperty(value = "应收")
    public String getShouldPayStr() {
        return BigDecimalUtil.formatMoney(this.shouldPay);
    }

    @ApiModelProperty(value = "累计销售")
    public String getTotalOrderAmountStr() {
        return BigDecimalUtil.formatMoney(this.totalOrderAmount);
    }
}