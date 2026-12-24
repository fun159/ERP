package cn.weiyisoft.platform.domain.wms.dto.stockpileLog;

import cn.weiyisoft.platform.domain.wms.entity.StockpileLog;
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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @author lai
* @date 2020-02-26
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class StockpileLogEditDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;

    @ApiModelProperty(value = "库存id")
    private Long stockpileId;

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

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "条码")
    private String barcode;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "变更库存")
    private BigDecimal changeStock;

    @ApiModelProperty(value = "变更后库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "增加_减少(0：减少，1：增加)")
    private Integer operateType;

    @ApiModelProperty(value = "变更时间")
    private Timestamp operateTime;

    @ApiModelProperty(value = "关联单据id")
    private Long relateId;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    /**
    * 实体转dto
    *
    * @return
    */
    public StockpileLog convertTo() {
        return  new StockpileLogEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param stockpileLog
    * @return
    */
    public static StockpileLogEditDto convertFrom(StockpileLog stockpileLog) {

        StockpileLogEditDto stockpileLogEditDto = new StockpileLogEditDtoConvert().reverse().convert(stockpileLog);

        return stockpileLogEditDto;

    }


    private static class StockpileLogEditDtoConvert extends  Converter<StockpileLogEditDto, StockpileLog> {


        @Override
        protected StockpileLog doForward(StockpileLogEditDto stockpileLogEditDto) {
            StockpileLog stockpileLog = new StockpileLog();
            BeanUtils.copyProperties(stockpileLogEditDto, stockpileLog);
            return stockpileLog;
        }

        @Override
        protected StockpileLogEditDto doBackward(StockpileLog stockpileLog) {
            StockpileLogEditDto stockpileLogEditDto = new StockpileLogEditDto();
            BeanUtils.copyProperties(stockpileLog, stockpileLogEditDto);
            return stockpileLogEditDto;
        }
    }
}