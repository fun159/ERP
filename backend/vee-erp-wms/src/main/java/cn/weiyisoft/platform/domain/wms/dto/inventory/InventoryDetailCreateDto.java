package cn.weiyisoft.platform.domain.wms.dto.inventory;

import cn.weiyisoft.platform.domain.wms.entity.InventoryDetail;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;

/**
* @author lai
* @date 2019-12-16
*/
@Data
@ApiModel
public class InventoryDetailCreateDto implements Serializable {

    @NotBlank(message = "skuSn不允许为空")
    @ApiModelProperty(value = "skuSn")
    private String skuSn;
    @ApiModelProperty(value = "盘点数量1(大单位)")
    private BigDecimal quantity1;
    @ApiModelProperty(value = "单位1")
    private String unit1;
    @NotNull(message = "盘点数量不允许为空")
    @ApiModelProperty(value = "盘点数量2(小单位)", required = true)
    private BigDecimal quantity2;
    @NotNull(message = "盘点单位不允许为空")
    @ApiModelProperty(value = "单位2", required = true)
    private String unit2;

    /**
    * 实体转dto
    *
    * @return
    */
    public InventoryDetail convertTo() {
        return  new InventoryDetailCreateDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param inventoryDetail
    * @return
    */
    public static InventoryDetailCreateDto convertFrom(InventoryDetail inventoryDetail) {

        InventoryDetailCreateDto inventoryDetailCreateDto = new InventoryDetailCreateDtoConvert().reverse().convert(inventoryDetail);

        return inventoryDetailCreateDto;

    }


    private static class InventoryDetailCreateDtoConvert extends  Converter<InventoryDetailCreateDto, InventoryDetail> {


        @Override
        protected InventoryDetail doForward(InventoryDetailCreateDto inventoryDetailCreateDto) {
            InventoryDetail inventoryDetail = new InventoryDetail();
            BeanUtils.copyProperties(inventoryDetailCreateDto, inventoryDetail);
            return inventoryDetail;
        }

        @Override
        protected InventoryDetailCreateDto doBackward(InventoryDetail inventoryDetail) {
            InventoryDetailCreateDto inventoryDetailCreateDto = new InventoryDetailCreateDto();
            BeanUtils.copyProperties(inventoryDetail, inventoryDetailCreateDto);
            return inventoryDetailCreateDto;
        }
    }
}