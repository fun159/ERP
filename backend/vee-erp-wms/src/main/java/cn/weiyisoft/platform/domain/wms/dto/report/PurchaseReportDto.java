package cn.weiyisoft.platform.domain.wms.dto.report;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Slf4j
@Data
@ApiModel
public class PurchaseReportDto {

    @ApiModelProperty(value = "抬头")
    private String title;

    @ApiModelProperty(value = "采购额")
    private BigDecimal amount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "开始时间")
    private Timestamp beginDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "结束时间")
    private Timestamp endDate;




    @ApiModelProperty(value = "销售额")
    public String getAmountStr() {
        return BigDecimalUtil.formatMoney(this.amount);
    }




}
