package cn.weiyisoft.platform.domain.sys.dto.user;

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
public class UserEditDto implements Serializable {

    private Long id;


    @ApiModelProperty(value = "商户名")
    private String tenantName;


    @ApiModelProperty(value = "登陆账号")
    private String userName;

    @ApiModelProperty(value = "真实姓名")
    private String realName;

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


    @ApiModelProperty(value = "角色id列表")
    private List<Long> roleIds = Lists.newArrayList();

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




    /**
    * 实体转dto
    *
    * @return
    */
    public User convertTo() {
        return  new UserEditDtoConvert().convert(this);
    }

    /**
    * dto转实体
    *
    * @param user
    * @return
    */
    public static UserEditDto convertFrom(User user) {

        UserEditDto userEditDto = new UserEditDtoConvert().reverse().convert(user);

        return userEditDto;

    }


    private static class UserEditDtoConvert extends  Converter<UserEditDto, User> {


        @Override
        protected User doForward(UserEditDto userEditDto) {
            User user = new User();
            BeanUtils.copyProperties(userEditDto, user);
            return user;
        }

        @Override
        protected UserEditDto doBackward(User user) {
            UserEditDto userEditDto = new UserEditDto();
            BeanUtils.copyProperties(user, userEditDto);
            return userEditDto;
        }
    }
}