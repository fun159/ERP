package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.Menu;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
* @author lai
* @date 2019-03-29
*/
@Data
@ApiModel
public class MenuDto implements Serializable {


    @NotNull(groups = {Update.class})
    private Long id;

    @ApiModelProperty(value = "父菜单ID，一级菜单为0")
    private Long pid;


    @NotBlank
    @ApiModelProperty(value = "菜单名称")
    private String name;

    /**
     * 创建时间
     */
//    @ApiModelProperty(value = "创建时间")
//    private Timestamp createTime;

    /**
     * 是否为外链 true/false
     */
    @ApiModelProperty(value = "是否为外链")
    private Integer isFrame;

    @ApiModelProperty(value = "组件路径")
    private String component;

    @ApiModelProperty(value = "组件名")
    private String componentName;

    @ApiModelProperty(value = "组件path")
    private String path;


    @ApiModelProperty(value = "菜单图标")
    private String icon;


    @ApiModelProperty(value = "排序")
    private Long sortBy;


    @ApiModelProperty(value = "是否缓存")
    private Boolean cache;

    @ApiModelProperty(value = "是否隐藏")
    private Boolean hidden;

    // 类型
    @ApiModelProperty(value = "类型(0:目录，1：菜单，2：按钮)")
    private Integer type;

    // 权限
    @ApiModelProperty(value = "权限")
    private String permission;

    @ApiModelProperty(value = "表单定义id")
    private Long formDefId;




    @ApiModelProperty(value = "子菜单列表")
    private List<MenuDto> children;




    public interface Update{}



    /**
    * 实体转dto
    *
    * @return
    */
    public Menu convertTo() {
        return  new MenuDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param menu
    * @return
    */
    public static MenuDto convertFrom(Menu menu) {

        MenuDto menuDto = new MenuDtoConvert().reverse().convert(menu);

        return menuDto;

    }


    private static class MenuDtoConvert extends  Converter<MenuDto, Menu> {


        @Override
        protected Menu doForward(MenuDto menuDto) {
            Menu menu = new Menu();
            BeanUtils.copyProperties(menuDto, menu);
            return menu;
        }

        @Override
        protected MenuDto doBackward(Menu menu) {
            MenuDto menuDto = new MenuDto();
            BeanUtils.copyProperties(menu, menuDto);
            return menuDto;
        }
    }
}