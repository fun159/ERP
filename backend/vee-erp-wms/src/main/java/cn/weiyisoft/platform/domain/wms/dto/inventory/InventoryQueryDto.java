package cn.weiyisoft.platform.domain.wms.dto.inventory;

import cn.weiyisoft.platform.domain.wms.entity.Inventory;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.google.common.base.Converter;
import java.sql.Timestamp;
import java.io.Serializable;
import org.springframework.beans.BeanUtils;

/**
* @author lai
* @date 2020-07-21
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class InventoryQueryDto implements Serializable {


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

    @ApiModelProperty(value = "创建者")
    private String createby;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createdate;

    @ApiModelProperty(value = "租户")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Inventory convertTo() {
        return  new InventoryQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inventory
    * @return
    */
    public static InventoryQueryDto convertFrom(Inventory inventory) {

        InventoryQueryDto inventoryQueryDto = new InventoryQueryDtoConvert().reverse().convert(inventory);

        return inventoryQueryDto;

    }


    private static class InventoryQueryDtoConvert extends  Converter<InventoryQueryDto, Inventory> {


        @Override
        protected Inventory doForward(InventoryQueryDto inventoryQueryDto) {
            Inventory inventory = new Inventory();
            BeanUtils.copyProperties(inventoryQueryDto, inventory);
            return inventory;
        }

        @Override
        protected InventoryQueryDto doBackward(Inventory inventory) {
            InventoryQueryDto inventoryQueryDto = new InventoryQueryDto();
            BeanUtils.copyProperties(inventory, inventoryQueryDto);
            return inventoryQueryDto;
        }
    }
}