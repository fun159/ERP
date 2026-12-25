package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;


/**
* @author lai
* @date 2020-03-03
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class InboundDetail implements Serializable {

    @NotNull(message = "生产计划明细id不允许为空")
    @ApiModelProperty(value = "生产计划明细id", required = true)
    private Long productPlanItemId;

    private Long inboundRequestId;

    @Min(value = 0, message = "入库数量不允许小于0")
    @NotNull(message = "入库数量不允许为空")
    @ApiModelProperty(value = "入库数量", required = true)
    private BigDecimal inboundQuantity;


}