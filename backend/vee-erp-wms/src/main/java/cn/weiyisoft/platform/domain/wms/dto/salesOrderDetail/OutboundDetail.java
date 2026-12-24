package cn.weiyisoft.platform.domain.wms.dto.salesOrderDetail;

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
public class OutboundDetail implements Serializable {

    @NotNull(message = "销售明细id不允许为空")
    @ApiModelProperty(value = "销售明细id", required = true)
    private Long salesDetailId;

    @Min(value = 0, message = "出库数量不允许小于0")
    @NotNull(message = "出库数量不允许为空")
    @ApiModelProperty(value = "出库数量", required = true)
    private BigDecimal outboundQuantity;


}