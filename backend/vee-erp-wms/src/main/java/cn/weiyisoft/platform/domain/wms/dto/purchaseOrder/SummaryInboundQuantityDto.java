package cn.weiyisoft.platform.domain.wms.dto.purchaseOrder;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class SummaryInboundQuantityDto {


    @ApiModelProperty(value = "采购/生产数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "已入库数量")
    private BigDecimal inboundQuantity;
}
