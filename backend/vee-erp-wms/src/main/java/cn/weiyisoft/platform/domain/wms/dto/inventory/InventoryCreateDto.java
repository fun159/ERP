package cn.weiyisoft.platform.domain.wms.dto.inventory;

import cn.weiyisoft.platform.domain.wms.entity.Inventory;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
* @author lai
* @date 2019-12-16
*/
@Data
@ApiModel("盘点创建dto")
public class InventoryCreateDto implements Serializable {

    @NotNull(message = "请先选择仓库")
    @ApiModelProperty(value = "所在仓库", required = true)
    private Long storehouseId;

    @ApiModelProperty(value = "备注")
    private String remark;




    @NotEmpty(message = "盘点明细不允许为空")
    @ApiModelProperty(value = "盘点明细", required = true)
    private List<InventoryDetailCreateDto> inventoryDetailCreateDtoList = Lists.newArrayList();







    /**
    * 实体转dto
    *
    * @return
    */
    public Inventory convertTo() {
        return  new InventoryCreteDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inventory
    * @return
    */
    public static InventoryCreateDto convertFrom(Inventory inventory) {

        InventoryCreateDto inventoryCreteDto = new InventoryCreteDtoConvert().reverse().convert(inventory);

        return inventoryCreteDto;

    }


    private static class InventoryCreteDtoConvert extends  Converter<InventoryCreateDto, Inventory> {


        @Override
        protected Inventory doForward(InventoryCreateDto inventoryCreteDto) {
            Inventory inventory = new Inventory();
            BeanUtils.copyProperties(inventoryCreteDto, inventory);
            return inventory;
        }

        @Override
        protected InventoryCreateDto doBackward(Inventory inventory) {
            InventoryCreateDto inventoryCreteDto = new InventoryCreateDto();
            BeanUtils.copyProperties(inventory, inventoryCreteDto);
            return inventoryCreteDto;
        }
    }
}