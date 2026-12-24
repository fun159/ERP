package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.Menu;
import cn.weiyisoft.platform.domain.sys.entity.Role;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Set;

/**
* @author lai
* @date 2019-03-28
*/
@Data
@ApiModel
public class RoleDto implements Serializable {

    @ApiModelProperty(value = "角色id")
    private Long id;


    @ApiModelProperty(value = "角色名称")
    private String name;

    @ApiModelProperty(value = "商户名称")
    private String tenantName;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "层级（0：平台级别，1：商户管理员级别，2：商户普通角色）")
    private Integer level;


    @ApiModelProperty(value = "是否只读(0：否，1：是)")
    private Integer isReadonly;


    private Set<Menu> menus;

    private String permissionIds;

    private String menusIds;




    /**
    * 实体转dto
    *
    * @return
    */
    public Role convertTo() {
        return  new RoleDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param role
    * @return
    */
    public static RoleDto convertFrom(Role role) {

        RoleDto roleDto = new RoleDtoConvert().reverse().convert(role);

        return roleDto;

    }


    private static class RoleDtoConvert extends  Converter<RoleDto, Role> {


        @Override
        protected Role doForward(RoleDto roleDto) {
            Role role = new Role();
            BeanUtils.copyProperties(roleDto, role);
            return role;
        }

        @Override
        protected RoleDto doBackward(Role role) {
            RoleDto roleDto = new RoleDto();
            BeanUtils.copyProperties(role, roleDto);
            return roleDto;
        }
    }
}