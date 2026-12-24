package cn.weiyisoft.platform.domain.wms.dto.productPlan;

import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;


/**
* @author lhs
* @date 2020-12-16
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel
public class ProductOutboundDto implements Serializable {

    @NotNull(message = "生产计划单id不允许为空")
    @ApiModelProperty(value = "生产计划单id", required = true)
    private Long orderId;

    @NotNull(message = "请选择仓库")
    @ApiModelProperty(value = "仓库id", required = true)
    private Long storehouseId;

    @NotNull(message = "出库时间不允许为空")
    @ApiModelProperty(value = "出库时间(yyyy-MM-dd HH:mm:ss)", required = true)
    private Timestamp outboundTime;

    @Valid
    @NotEmpty(message = "出库明细列表不允许为空")
    @ApiModelProperty(value = "出库明细列表", required = true)
    List<OutboundDetail> outboundDetailList = Lists.newArrayList();


}