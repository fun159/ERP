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
public class StockpileQueryDto implements Serializable {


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

    @ApiModelProperty(value = "搜索关键字（商品名称/条码/货号）")
    private String searchText;



    @ApiModelProperty(value = "是否老板级别（0：否，1：是）")
    private Integer isBoss;

    @ApiModelProperty(value = "当前用户id")
    private Long currentUserId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Stockpile convertTo() {
        return  new StockpileQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param stockpile
    * @return
    */
    public static StockpileQueryDto convertFrom(Stockpile stockpile) {

        StockpileQueryDto stockpileQueryDto = new StockpileQueryDtoConvert().reverse().convert(stockpile);

        return stockpileQueryDto;

    }


    private static class StockpileQueryDtoConvert extends  Converter<StockpileQueryDto, Stockpile> {


        @Override
        protected Stockpile doForward(StockpileQueryDto stockpileQueryDto) {
            Stockpile stockpile = new Stockpile();
            BeanUtils.copyProperties(stockpileQueryDto, stockpile);
            return stockpile;
        }

        @Override
        protected StockpileQueryDto doBackward(Stockpile stockpile) {
            StockpileQueryDto stockpileQueryDto = new StockpileQueryDto();
            BeanUtils.copyProperties(stockpile, stockpileQueryDto);
            return stockpileQueryDto;
        }
    }
}