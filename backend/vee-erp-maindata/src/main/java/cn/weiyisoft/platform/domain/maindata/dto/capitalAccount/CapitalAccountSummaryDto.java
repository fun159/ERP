package cn.weiyisoft.platform.domain.maindata.dto.capitalAccount;


import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CapitalAccountSummaryDto {
    @ApiModelProperty(value = "总余额")
    private BigDecimal totalAmount;


    @ApiModelProperty(value = "总余额")
    public String getTotalAmountStr() {
        return BigDecimalUtil.formatMoney(this.totalAmount);
    }

    @ApiModelProperty(value = "账户列表")
    List<CapitalAccountDto> capitalAccountDtoList = Lists.newArrayList();

}