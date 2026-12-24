package cn.weiyisoft.platform.domain.wms.dto.report;


import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Objects;

@Data
public class ReceivableDto {
    @ApiModelProperty(value = "客户id")
    private int customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "客户联系电话")
    private String phone;

    @ApiModelProperty(value = "头像")
    private Integer header;

    @ApiModelProperty(value = "应收金额")
    private BigDecimal receivableAmount;

    @ApiModelProperty(value = "客户类型")
    private Integer type;

    @ApiModelProperty(value = "客户类型")
    public String getTypeLabel() {
        if (Objects.equals(type, 1)) {
            return "普通客户";
        } else if (Objects.equals(type, 2)) {
            return "中客户";
        } else if (Objects.equals(type, 3)) {
            return "大客户";
        } else if (Objects.equals(type, 4)) {
            return "VIP客户";
        } else {
            return "其他";
        }

    }

    @ApiModelProperty(value = "应收金额")
    public String getReceivableAmountStr() {
        return BigDecimalUtil.formatMoney(this.receivableAmount);
    }


}
