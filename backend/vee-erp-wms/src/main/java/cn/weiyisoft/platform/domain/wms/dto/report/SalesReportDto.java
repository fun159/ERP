package cn.weiyisoft.platform.domain.wms.dto.report;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Slf4j
@Data
public class SalesReportDto {

    @ApiModelProperty(value = "抬头")
    private String title;

    @ApiModelProperty(value = "销售额")
    private BigDecimal salesAmount;

    @ApiModelProperty(value = "毛利")
    private BigDecimal profitAmount;

    @ApiModelProperty(value = "商品总成本")
    private BigDecimal totalCost;

    // 新艺没有商品费用
    @ApiModelProperty(value = "商品费用")
    private BigDecimal totalFee;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "开始时间")
    private Timestamp beginDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "结束时间")
    private Timestamp endDate;




    @ApiModelProperty(value = "销售额")
    public String getSalesAmountStr() {
        return BigDecimalUtil.formatMoney(this.salesAmount);
    }


    @ApiModelProperty(value = "毛利")
    public String getProfitAmountStr() {
        return BigDecimalUtil.formatMoney(this.profitAmount);
    }


}
