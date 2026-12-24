package cn.weiyisoft.platform.domain.wms.dto.stockpile;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class StockBySpuDto {

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "单价")
    private String goodsUnit;

    @ApiModelProperty(value = "库存")
    private BigDecimal quantity;

    @ApiModelProperty(value = "库存")
    private String quantityStr;

    @ApiModelProperty(value = "商品图片")
    private String pic;

    @ApiModelProperty(value = "价格区间")
    private String priceRange;

    @ApiModelProperty(value = "超过预警线")
    private Integer execeedThreshold;


}
