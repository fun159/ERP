package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class PickProductMaterialDto {

    @NotNull(message = "明细id不允许为空")
    @ApiModelProperty(value = "明细id", required = true)
    private Long productPlanItemId;

    @Valid
    @NotEmpty(message = "原料列表不允许为空")
    @ApiModelProperty(value = "所需要原材料列表")
    List<PickProductMaterialDetailDto> pickProductMaterialDetailDtos = Lists.newArrayList();
}

