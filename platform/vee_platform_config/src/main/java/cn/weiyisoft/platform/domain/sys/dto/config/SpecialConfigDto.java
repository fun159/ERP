package cn.weiyisoft.platform.domain.sys.dto.config;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel
public class SpecialConfigDto {

    @ApiModelProperty(value = "是否多仓库")
    private Boolean isMultiStorehouse;

    @ApiModelProperty(value = "是否多规格")
    private Boolean isMultiSku;

    @ApiModelProperty(value = "是否启用重量属性")
    private Boolean enableWeight;

    @ApiModelProperty(value = "是否启用超库存出库")
    private Boolean enableOverstockDelivery;

    @ApiModelProperty(value = "启用批次号")
    private Boolean enableBatchSn;


    @ApiModelProperty(value = "是否多单位")
    private Boolean isMultiUnit;

    @ApiModelProperty(value = "库存成本计算方式：0:普通，1：移动平均")
    private Integer stockCostCalType;





}
