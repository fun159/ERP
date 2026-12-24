package cn.weiyisoft.platform.domain.wms.dto.stockpile;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;


/**
* @author lai
* @date 2020-02-26
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class StockpileExportDto implements Serializable {

    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    @Excel(name = "序号" ,width = 20,orderNum = "1")
    @ApiModelProperty(value = "序号")
    private Integer num;

    @Excel(name = "仓库名称" ,width = 30,orderNum = "2")
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @Excel(name = "商品名称" ,width = 30,orderNum = "3")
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

    @Excel(name = "规格" ,width = 30 ,orderNum = "4")
    @ApiModelProperty(value = "规格")
    private String specification;

    @Excel(name = "总库存" ,width = 30 ,orderNum = "5")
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
    public static StockpileExportDto convertFrom(Stockpile stockpile) {

        StockpileExportDto stockpileDto = new StockpileDtoConvert().reverse().convert(stockpile);

        return stockpileDto;

    }


    private static class StockpileDtoConvert extends  Converter<StockpileExportDto, Stockpile> {


        @Override
        protected Stockpile doForward(StockpileExportDto stockpileDto) {
            Stockpile stockpile = new Stockpile();
            BeanUtils.copyProperties(stockpileDto, stockpile);
            return stockpile;
        }

        @Override
        protected StockpileExportDto doBackward(Stockpile stockpile) {
            StockpileExportDto stockpileDto = new StockpileExportDto();
            BeanUtils.copyProperties(stockpile, stockpileDto);
            return stockpileDto;
        }
    }
}