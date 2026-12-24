package cn.weiyisoft.platform.domain.sys.dto.user;

import cn.weiyisoft.platform.domain.sys.entity.Role;
import cn.weiyisoft.platform.domain.sys.entity.User;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

/**
* @author lai
* @date 2019-04-01
*/
@Data
@ApiModel
public class UserDto implements Serializable {

    private Long id;


    @ApiModelProperty(value = "商户名")
    private String tenantName;


    @ApiModelProperty(value = "用户名")
    private String userName;

    @ApiModelProperty(value = "头像")
    private String avatar;


    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "状态  0：禁用   1：正常")
    private Integer isEnabled;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序")
    private Integer sortBy;

    /**
     * 部门id
     */
    @ApiModelProperty(value = "部门id")
    private Long deptId;


    @ApiModelProperty(value = "部门名称")
    private String deptName;










    /**
     * 真实姓名
     */
    @ApiModelProperty(value = "真实姓名")
    private String realName;


    // 非持久化
    @ApiModelProperty(value = "角色列表")
    private List<Role> roles = Lists.newArrayList();


    // 非持久化
    @ApiModelProperty(value = "角色列表")
    private String userPermission;

    private String openId;



    /**
    * 实体转dto
    *
    * @return
    */
    public User convertTo() {
        return  new UserDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param user
    * @return
    */
    public static UserDto convertFrom(User user) {

        UserDto userDto = new UserDtoConvert().reverse().convert(user);

        return userDto;

    }


    private static class UserDtoConvert extends  Converter<UserDto, User> {


        @Override
        protected User doForward(UserDto userDto) {
            User user = new User();
            BeanUtils.copyProperties(userDto, user);
            return user;
        }

        @Override
        protected UserDto doBackward(User user) {
            UserDto userDto = new UserDto();
            BeanUtils.copyProperties(user, userDto);
            return userDto;
        }
    }
}
