package cn.weiyisoft.platform.domain.wms.dto.report;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Objects;

@Data
@ApiModel
public class StockReportTopDto {

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "总成本")
    private Long totalCost;

    @ApiModelProperty(value = "商品图片")
    private String pic;

    @ApiModelProperty(value = "库存")
    private BigDecimal quantity;


    @ApiModelProperty(value = "库存")
    private String quantityStr;

    @ApiModelProperty(value = "单位")
    private String unit;


    @ApiModelProperty(value = "最小价格")
    private BigDecimal minPrice;

    @ApiModelProperty(value = "最高价格")
    private BigDecimal maxPrice;




    @ApiModelProperty(value = "价格")
    public String getPriceStr() {
        if (Objects.isNull(minPrice)) {
            return "";
        }
        if (BigDecimalUtil.equal(minPrice, maxPrice)) {
            return BigDecimalUtil.formatMoney(this.minPrice);
        }
        return String.join("-", BigDecimalUtil.formatMoney(this.minPrice), BigDecimalUtil.formatMoney(maxPrice));
    }


}
