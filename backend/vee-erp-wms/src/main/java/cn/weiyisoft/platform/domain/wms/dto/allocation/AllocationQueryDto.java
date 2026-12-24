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
public class AllocationQueryDto implements Serializable {


    @ApiModelProperty(value = "移出仓库id")
    private Long outStorehouseId;

    @ApiModelProperty(value = "移出仓库名称")
    private String outStorehouseName;

    @ApiModelProperty(value = "移入仓库id")
    private Long inStorehouseId;

    @ApiModelProperty(value = "移入仓库名称")
    private String inStorehouseName;

    @ApiModelProperty(value = "调拨数量")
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

    @ApiModelProperty(value = "规格")
    private String specification;

    @ApiModelProperty(value = "库存")
    private BigDecimal stock;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间(格式：yyyy-MM-dd HH:mm:ss)")
    private Timestamp updateTime;

    @ApiModelProperty(value = "创建人")
    private String createUserName;

    @ApiModelProperty(value = "更新人")
    private String updateUserName;

    @ApiModelProperty(value = "租户id")
    private Long tenantId;

    /**
    * 实体转dto
    *
    * @return
    */
    public Allocation convertTo() {
        return  new AllocationQueryDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param allocation
    * @return
    */
    public static AllocationQueryDto convertFrom(Allocation allocation) {

        AllocationQueryDto allocationQueryDto = new AllocationQueryDtoConvert().reverse().convert(allocation);

        return allocationQueryDto;

    }


    private static class AllocationQueryDtoConvert extends  Converter<AllocationQueryDto, Allocation> {


        @Override
        protected Allocation doForward(AllocationQueryDto allocationQueryDto) {
            Allocation allocation = new Allocation();
            BeanUtils.copyProperties(allocationQueryDto, allocation);
            return allocation;
        }

        @Override
        protected AllocationQueryDto doBackward(Allocation allocation) {
            AllocationQueryDto allocationQueryDto = new AllocationQueryDto();
            BeanUtils.copyProperties(allocation, allocationQueryDto);
            return allocationQueryDto;
        }
    }
}