package cn.weiyisoft.platform.domain.wms.dto.allocation;

import cn.weiyisoft.platform.domain.wms.entity.Allocation;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
* @author lhs
* @date 2020-12-05
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class AllocationEditDto implements Serializable {
    @ApiModelProperty(value = "调拨id")
    private Long id;

    @NotNull(message = "移出仓库id不允许为空")
    @ApiModelProperty(value = "移出仓库id", required = true)
    private Long outStorehouseId;

    @ApiModelProperty(value = "移出仓库名称")
    private String outStorehouseName;

    @NotNull(message = "移入仓库id不允许为空")
    @ApiModelProperty(value = "移入仓库id", required = true)
    private Long inStorehouseId;

    @ApiModelProperty(value = "移入仓库名称")
    private String inStorehouseName;

    @NotNull(message = "调拨数量不允许为空")
    @ApiModelProperty(value = "调拨数量", required = true)
    private BigDecimal allocation;

    @ApiModelProperty(value = "调拨原因")
    private String allocationReason;

    @ApiModelProperty(value = "调拨时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp allocationTime;

    @ApiModelProperty(value = "调拨人id")
    private Long allocationUserId;

    @ApiModelProperty(value = "调拨人姓名")
    private String allocationUserName;

    @ApiModelProperty(value = "商品id")
    private Long spuId;

    @ApiModelProperty(value = "货号")
    private String goodsSn;

    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    @ApiModelProperty(value = "单位")
    private String goodsUnit;

    @ApiModelProperty(value = "sku_sn")
    private String skuSn;

    @ApiModelProperty(value = "条码")
    private String barcode;

    @NotBlank(message = "规格不允许为空")
    @ApiModelProperty(value = "规格", required = true)
    private String specification;

    @ApiModelProperty(value = "库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "备注")
    private String remark;


    /**
    * 实体转dto
    *
    * @return
    */
    public Allocation convertTo() {
        return  new AllocationEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param allocation
    * @return
    */
    public static AllocationEditDto convertFrom(Allocation allocation) {

        AllocationEditDto allocationEditDto = new AllocationEditDtoConvert().reverse().convert(allocation);

        return allocationEditDto;

    }


    private static class AllocationEditDtoConvert extends  Converter<AllocationEditDto, Allocation> {


        @Override
        protected Allocation doForward(AllocationEditDto allocationEditDto) {
            Allocation allocation = new Allocation();
            BeanUtils.copyProperties(allocationEditDto, allocation);
            return allocation;
        }

        @Override
        protected AllocationEditDto doBackward(Allocation allocation) {
            AllocationEditDto allocationEditDto = new AllocationEditDto();
            BeanUtils.copyProperties(allocation, allocationEditDto);
            return allocationEditDto;
        }
    }
}