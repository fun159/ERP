package cn.weiyisoft.platform.domain.maindata.dto.carrier;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "承运商查询条件")
public class CarrierQueryDto implements Serializable {

    @ApiModelProperty("承运商名称")
    private String name;

    @ApiModelProperty("联系人")
    private String contactPeople;

    @ApiModelProperty("电话")
    private String phone;

    @ApiModelProperty("状态（0 禁用，1 启用）")
    private Integer status;

    @ApiModelProperty("搜索关键词")
    private String searchTxt;

    // 不提供请求参数绑定用的 setter，查询前由后端从会话写入租户。
    @Setter(AccessLevel.NONE)
    @ApiModelProperty(hidden = true)
    private Long tenantId;
}
