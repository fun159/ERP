package cn.weiyisoft.platform.domain.sys.dto.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author jie
 * @date 2018-12-20
 */
@NoArgsConstructor
@Builder
@Data
@AllArgsConstructor
public class MenuMetaVo implements Serializable {

    @ApiModelProperty(value = "tab中显示标题")
    private String title;

    @ApiModelProperty(value = "icon")
    private String icon;

    @ApiModelProperty(value = "不缓存")
    private Boolean noCache;


}
