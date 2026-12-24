package cn.weiyisoft.platform.domain.wms.dto.report;


import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel
public class PayableDto {
    @ApiModelProperty(value = "供应商id")
    private int supplierId;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "供应商联系电话")
    private String phone;

    @ApiModelProperty(value = "头像")
    private Integer header;

    @ApiModelProperty(value = "应付金额")
    private BigDecimal payableAmount;

    @ApiModelProperty(value = "应付金额")
    public String getPayableAmountStr() {
        return BigDecimalUtil.formatMoney(this.payableAmount);
    }


}
