package cn.weiyisoft.platform.domain.wms.dto.stockpile;

import cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;


/**
* @author lai
* @date 2020-02-26
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class StockpileDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "批次号")
    private String batchSn;

    @ApiModelProperty(value = "批次时间")
    private Timestamp batchTime;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "条码")
    private String barcode;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    @ApiModelProperty(value = "库存成本")
    private BigDecimal stockCost;


    @ApiModelProperty("库存预警阈值")
    private BigDecimal alertStockThreshold;

    /**
    * 实体转dto
    *
    * @return
    */
    public Stockpile convertTo() {
        return  new StockpileDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param stockpile
    * @return
    */
    public static StockpileDto convertFrom(Stockpile stockpile) {

        StockpileDto stockpileDto = new StockpileDtoConvert().reverse().convert(stockpile);

        return stockpileDto;

    }


    private static class StockpileDtoConvert extends  Converter<StockpileDto, Stockpile> {


        @Override
        protected Stockpile doForward(StockpileDto stockpileDto) {
            Stockpile stockpile = new Stockpile();
            BeanUtils.copyProperties(stockpileDto, stockpile);
            return stockpile;
        }

        @Override
        protected StockpileDto doBackward(Stockpile stockpile) {
            StockpileDto stockpileDto = new StockpileDto();
            BeanUtils.copyProperties(stockpile, stockpileDto);
            return stockpileDto;
        }
    }
}