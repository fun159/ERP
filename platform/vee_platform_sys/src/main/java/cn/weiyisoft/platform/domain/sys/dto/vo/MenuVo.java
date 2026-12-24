package cn.weiyisoft.platform.domain.sys.dto.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 构建前端路由时用到
 * @author jie
 * @date 2018-12-20
 */
@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class MenuVo implements Serializable {

    @ApiModelProperty(value = "组件名称")
    private String name;

    @ApiModelProperty(value = "组件访问路径")
    private String path;

    private String redirect;

    @ApiModelProperty(value = "组件位置")
    private String component;

    private Boolean alwaysShow;

    @ApiModelProperty(value = "组件元数据信息")
    private MenuMetaVo meta;

    @ApiModelProperty(value = "是否隐藏菜单")
    private Boolean hidden;

    @ApiModelProperty(value = "子组件列表")
    private List<MenuVo> children;

    @ApiModelProperty(value = "类型(0:目录，1：菜单，2：按钮)")
    private Integer type;
}
