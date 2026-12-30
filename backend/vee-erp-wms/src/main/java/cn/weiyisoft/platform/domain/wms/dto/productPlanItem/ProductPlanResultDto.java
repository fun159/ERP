package cn.weiyisoft.platform.domain.wms.dto.productPlanItem;

import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

@Data
public class ProductPlanResultDto {
    @NotNull(message = "生产计划明细不能为空")
    private Long productPlanItemId;

    @NotNull(message = "实际产量不能为空")
    @DecimalMin(value = "0", inclusive = false, message = "实际产量必须大于零")
    @Digits(integer = 26, fraction = 4)
    private BigDecimal actualQuantity;

    @NotNull(message = "合格数量不能为空")
    @DecimalMin(value = "0", message = "合格数量不能小于零")
    @Digits(integer = 26, fraction = 4)
    private BigDecimal qualifiedQuantity;

    private BigDecimal inboundQuantity;

    @NotNull(message = "不合格数量不能为空")
    @DecimalMin(value = "0", message = "不合格数量不能小于零")
    @Digits(integer = 26, fraction = 4)
    private BigDecimal rejectedQuantity;

    @Size(max = 200, message = "质检备注不能超过 200 字")
    private String remark;
}
