package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class GenProductPlanItemDto {

    @NotNull(message = "明细id不允许为空")
    @ApiModelProperty(value = "明细id", required = true)
    private Long productPlanItemId;

    @Valid
    @ApiModelProperty(value = "所需要原材料列表")
    List<GenProductPlanItemMaterialDto> productPlanItemMaterialDtoList = Lists.newArrayList();
}

