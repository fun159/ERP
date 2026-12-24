package cn.weiyisoft.platform.domain.wms.dto.report;


import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel
public class StockReportDto {
    @ApiModelProperty(value = "库存成本")
    private BigDecimal totalCost;

    public String getTotalCostStr() {
        return BigDecimalUtil.formatMoney(totalCost);
    }

    @ApiModelProperty(value = "库存数量")
    private BigDecimal totalNum;

    public String getTotalNumStr() {
        return BigDecimalUtil.formatMoney(totalNum);
    }

    @ApiModelProperty(value = "库存预警个数")
    private Integer stockWarningNum;


    @ApiModelProperty(value = "库存成本前十")
    private List<StockReportTopDto> stockReportTopDtoList = Lists.newArrayList();





}
