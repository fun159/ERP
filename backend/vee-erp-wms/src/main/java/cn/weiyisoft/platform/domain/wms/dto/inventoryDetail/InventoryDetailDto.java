package cn.weiyisoft.platform.domain.wms.dto.inventoryDetail;

import cn.weiyisoft.platform.domain.wms.entity.InventoryDetail;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.math.BigDecimal;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;


/**
* @author lai
* @date 2020-07-21
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class InventoryDetailDto implements Serializable {

    @ApiModelProperty(value = "盘点明细id")
    private Long id;

    @ApiModelProperty(value = "盘点号")
    private String inventorySn;

    @ApiModelProperty(value = "盘点id")
    private Long inventoryId;

    @ApiModelProperty(value = "所在仓库")
    private Long storehouseId;

    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @ApiModelProperty(value = "spu_id")
    private Long spuId;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "条码")
    private String barcode;

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "盘点数量1")
    private BigDecimal quantity1;

    @ApiModelProperty(value = "单位1")
    private String unit1;

    @ApiModelProperty(value = "盘点数量2")
    private BigDecimal quantity2;

    @ApiModelProperty(value = "单位2")
    private String unit2;

    @ApiModelProperty(value = "原库存")
    private BigDecimal originQuantity;

    @ApiModelProperty(value = "盘盈/盘亏数量")
    private BigDecimal different;

    @ApiModelProperty(value = "销售盘盈/亏金额")
    private BigDecimal salesDiff;

    @ApiModelProperty(value = "成本盘盈/亏金额")
    private BigDecimal costDiff;

    @ApiModelProperty(value = "1：盘盈 0： 盘亏")
    private Integer type;

    @ApiModelProperty(value = "租户")
    private Long tenantId;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    /**
    * 实体转dto
    *
    * @return
    */
    public InventoryDetail convertTo() {
        return  new InventoryDetailDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inventoryDetail
    * @return
    */
    public static InventoryDetailDto convertFrom(InventoryDetail inventoryDetail) {

        InventoryDetailDto inventoryDetailDto = new InventoryDetailDtoConvert().reverse().convert(inventoryDetail);

        return inventoryDetailDto;

    }


    private static class InventoryDetailDtoConvert extends  Converter<InventoryDetailDto, InventoryDetail> {


        @Override
        protected InventoryDetail doForward(InventoryDetailDto inventoryDetailDto) {
            InventoryDetail inventoryDetail = new InventoryDetail();
            BeanUtils.copyProperties(inventoryDetailDto, inventoryDetail);
            return inventoryDetail;
        }

        @Override
        protected InventoryDetailDto doBackward(InventoryDetail inventoryDetail) {
            InventoryDetailDto inventoryDetailDto = new InventoryDetailDto();
            BeanUtils.copyProperties(inventoryDetail, inventoryDetailDto);
            return inventoryDetailDto;
        }
    }
}