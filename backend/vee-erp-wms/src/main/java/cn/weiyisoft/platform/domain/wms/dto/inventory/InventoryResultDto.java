package cn.weiyisoft.platform.domain.wms.dto.inventory;

import cn.weiyisoft.platform.base.util.BigDecimalUtil;
import cn.weiyisoft.platform.domain.wms.dto.inventoryDetail.InventoryDetailDto;
import cn.weiyisoft.platform.domain.wms.entity.Inventory;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

/**
* @author lai
* @date 2019-12-16
*/
@Data
@ApiModel
public class InventoryResultDto implements Serializable {
    @ApiModelProperty(value = "id")
    private Long id;
    @ApiModelProperty(value = "盘点号")
    private String inventorySn;
    @ApiModelProperty(value = "所在仓库")
    private Long storehouseId;
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;
    @ApiModelProperty(value = "0：已盘点，未调库， 1：已调库")
    private Integer status;
    @ApiModelProperty(value = "备注")
    private String remark;
    @ApiModelProperty(value = "盘点人")
    private String createby;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "盘点时间", example = "2019-08-19 08:51:00" )
    private Timestamp createdate;

    @ApiModelProperty(value = "1：盘盈 0： 盘亏（判断整体盘盈/盘亏）")
    private Integer type;

    @ApiModelProperty(value = "1：盘盈 0： 盘亏（判断成本盘盈/盘亏）")
    private Integer costType;

    @ApiModelProperty(value = "1：盘盈 0： 盘亏（判断销售盘盈/盘亏）")
    private Integer salesType;

    @ApiModelProperty(value = "盘盈/盘亏数量(根据type判断是否盘盈/盘亏)")
    private BigDecimal different;

    @ApiModelProperty(value = "盘盈/盘亏数量(根据type判断是否盘盈/盘亏)")
    public String getDifferentStr() {
        return BigDecimalUtil.formatMoney(this.different);
    }

    @ApiModelProperty(value = "销售盘盈/盘亏金额")
    private BigDecimal salesDifferent;

    @ApiModelProperty(value = "销售盘盈/盘亏金额")
    public String getSalesDifferentStr() {
        return BigDecimalUtil.formatMoney(this.salesDifferent);
    }


    @ApiModelProperty(value = "成本盘盈/盘亏金额")
    private BigDecimal costDifferent;

    @ApiModelProperty(value = "成本盘盈/盘亏金额")
    public String getCostDifferentStr() {
        return BigDecimalUtil.formatMoney(this.costDifferent);
    }




    @ApiModelProperty(value = "盘点数与库存是否相等")
    public boolean equaled;



    @ApiModelProperty(value = "盘点明细")
    private List<InventoryDetailDto> inventoryDetailDtoList = Lists.newArrayList();




    /**
    * 实体转dto
    *
    * @return
    */
    public Inventory convertTo() {
        return  new InventoryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inventory
    * @return
    */
    public static InventoryResultDto convertFrom(Inventory inventory) {

        InventoryResultDto inventoryDto = new InventoryDtoConvert().reverse().convert(inventory);

        return inventoryDto;

    }


    private static class InventoryDtoConvert extends  Converter<InventoryResultDto, Inventory> {


        @Override
        protected Inventory doForward(InventoryResultDto inventoryDto) {
            Inventory inventory = new Inventory();
            BeanUtils.copyProperties(inventoryDto, inventory);
            return inventory;
        }

        @Override
        protected InventoryResultDto doBackward(Inventory inventory) {
            InventoryResultDto inventoryDto = new InventoryResultDto();
            BeanUtils.copyProperties(inventory, inventoryDto);
            return inventoryDto;
        }
    }
}