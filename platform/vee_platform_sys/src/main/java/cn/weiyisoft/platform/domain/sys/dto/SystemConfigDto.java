package cn.weiyisoft.platform.domain.sys.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel
public class SystemConfigDto {

    @ApiModelProperty("敏感信息开关，1：开，0：关; 开关为开时，不显示敏感信息")
    private Integer sensitiveSwitch;
}
