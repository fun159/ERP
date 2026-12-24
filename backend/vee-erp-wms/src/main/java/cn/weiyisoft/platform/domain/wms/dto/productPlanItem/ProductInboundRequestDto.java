package cn.weiyisoft.platform.domain.wms.dto.productPlanItem;

import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
public class ProductInboundRequestDto {
    private Long id;
    private Long productPlanId;
    private String orderSn;
    private Long productPlanItemId;
    private BigDecimal quantity;
    private BigDecimal qualifiedQuantity;
    private Timestamp confirmedAt;

    @Data
    public static class Submission {
        @NotNull(message = "生产计划明细不能为空")
        private Long productPlanItemId;

        @NotNull(message = "申请数量不能为空")
        @DecimalMin(value = "0", inclusive = false, message = "申请数量必须大于零")
        @Digits(integer = 26, fraction = 4)
        private BigDecimal quantity;
    }
}
