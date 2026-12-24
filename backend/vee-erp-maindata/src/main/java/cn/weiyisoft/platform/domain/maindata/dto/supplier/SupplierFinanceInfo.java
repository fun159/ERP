package cn.weiyisoft.platform.domain.maindata.dto.supplier;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class SupplierFinanceInfo {

    @ApiModelProperty(value = "应付")
    private BigDecimal shouldPay;

    @ApiModelProperty(value = "累计采购")
    private BigDecimal totalOrderAmount;


    @ApiModelProperty(value = "应付")
    public String getShouldPayStr() {
        return BigDecimalUtil.formatMoney(this.shouldPay);
    }

    @ApiModelProperty(value = "累计采购")
    public String getTotalOrderAmountStr() {
        return BigDecimalUtil.formatMoney(this.totalOrderAmount);
    }

}
