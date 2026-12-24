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
public class StockpileEditDto implements Serializable {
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

    @ApiModelProperty(value = "租户id")
    private Long tenantId;


    /**
    * 实体转dto
    *
    * @return
    */
    public Stockpile convertTo() {
        return  new StockpileEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param stockpile
    * @return
    */
    public static StockpileEditDto convertFrom(Stockpile stockpile) {

        StockpileEditDto stockpileEditDto = new StockpileEditDtoConvert().reverse().convert(stockpile);

        return stockpileEditDto;

    }


    private static class StockpileEditDtoConvert extends  Converter<StockpileEditDto, Stockpile> {


        @Override
        protected Stockpile doForward(StockpileEditDto stockpileEditDto) {
            Stockpile stockpile = new Stockpile();
            BeanUtils.copyProperties(stockpileEditDto, stockpile);
            return stockpile;
        }

        @Override
        protected StockpileEditDto doBackward(Stockpile stockpile) {
            StockpileEditDto stockpileEditDto = new StockpileEditDto();
            BeanUtils.copyProperties(stockpile, stockpileEditDto);
            return stockpileEditDto;
        }
    }
}