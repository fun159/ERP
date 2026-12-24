package cn.weiyisoft.platform.domain.wms.dto.salesOrder;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("销售台账")
public class SalesSummaryDto {

    @ApiModelProperty(value = "本月销售笔数")
    private Long salesOrderCount;

    @ApiModelProperty(value = "本月销售收入")
    private BigDecimal salesIncomeAmount;

    @ApiModelProperty(value = "应付")
    private BigDecimal accountPayable;

    @ApiModelProperty(value = "应收")
    private BigDecimal accountReceivable;

    @ApiModelProperty(value = "当日销售额")
    private BigDecimal currentDateSalesAmount;

}
