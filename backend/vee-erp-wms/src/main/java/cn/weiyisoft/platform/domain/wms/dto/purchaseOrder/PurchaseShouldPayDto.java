package cn.weiyisoft.platform.domain.wms.dto.purchaseOrder;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@ApiModel
public class PurchaseShouldPayDto implements Serializable {

    @ApiModelProperty(value = "序列号")
    private Long id;

    @ApiModelProperty(value = "采购单号")
    private String orderSn;

    @ApiModelProperty(value = "采购时间")
    private Timestamp purchaseDate;


    @ApiModelProperty(value = "采购时间")
    public String getPurchaseDateStr() {
        return StringUtils.trimToEmpty(DateUtil.format(this.getPurchaseDate(), "yyyy-MM-dd"));
    }

    @ApiModelProperty(value = "待付金额")
    private BigDecimal waitAmount;

    public String getWaitAmountStr() {
        return BigDecimalUtil.formatMoney(this.getWaitAmount());
    }



}
