package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.User;
import com.google.common.base.Converter;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

/**
* @author lai
* @date 2019-04-01
*/
@Data
@ApiModel
public class AuthUserDto implements Serializable {

    private Long id;


    @ApiModelProperty(value = "商户id")
    private Long tenantId;

    @ApiModelProperty(value = "用户名")
    private String userName;

    @ApiModelProperty(value = "头像")
    private String avatar;


    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "状态  0：禁用   1：正常")
    private Integer enabled;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createTime;

    @ApiModelProperty(value = "真实姓名")
    private String realName;




    // 非持久化
    @ApiModelProperty(value = "权限列表")
    private List<String> roles = Lists.newArrayList();


    @ApiModelProperty(value = "扩展信息")
    private Map<String, Object> extendsInfo = Maps.newHashMap();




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
    public static AuthUserDto convertFrom(User user) {

        AuthUserDto userDto = new UserDtoConvert().reverse().convert(user);

        return userDto;

    }


    private static class UserDtoConvert extends  Converter<AuthUserDto, User> {


        @Override
        protected User doForward(AuthUserDto userDto) {
            User user = new User();
            BeanUtils.copyProperties(userDto, user);
            return user;
        }

        @Override
        protected AuthUserDto doBackward(User user) {
            AuthUserDto userDto = new AuthUserDto();
            BeanUtils.copyProperties(user, userDto);
            return userDto;
        }
    }
}