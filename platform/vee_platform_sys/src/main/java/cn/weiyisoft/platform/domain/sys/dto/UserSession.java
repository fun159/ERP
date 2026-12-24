package cn.weiyisoft.platform.domain.sys.dto;

import cn.weiyisoft.platform.domain.sys.entity.User;
import com.google.common.base.Converter;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.util.Date;
import java.util.List;

@Data
public class UserSession {

    @ApiModelProperty(value = "用户id")
    private Long id;


    /**
     * 商户id
     */
    @ApiModelProperty(value = "商户id")
    private Long tenantId;



    /**
     * 用户名
     */
    @ApiModelProperty(value = "用户登陆账号")
    private String userName;

    /**
     *  姓名
     */
    @ApiModelProperty(value = "真实姓名")
    private String realName;


    /**
     * 邮箱
     */
    @ApiModelProperty(value = "邮箱")
    private String email;

    /**
     * 手机号
     */
    @ApiModelProperty(value = "mobile")
    private String mobile;

    /**
     * 状态  0：禁用   1：正常
     */
    @ApiModelProperty(value = "状态  0：禁用   1：正常")
    private Integer status;

    /**
     * 角色ID列表
     */
    private List<Long> roleIdList;

    /**
     * 创建者ID
     */
    private Long createUserId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 部门名称
     */
    @ApiModelProperty(value = "部门名称")
    private String deptName;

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
        return  new UserSessionConvert().convert(this);
    }

    /**
     * dto转实体
     *
     * @param member
     * @return
     */
    public static UserSession convertFrom(User member) {
        return new UserSessionConvert().reverse().convert(member);

    }


    private static class UserSessionConvert extends Converter<UserSession, User> {


        @Override
        protected User doForward(UserSession userSession) {
            User user = new User();
            BeanUtils.copyProperties(userSession, user);
            return user;
        }

        @Override
        protected UserSession doBackward(User user) {
            UserSession userSession = new UserSession();
            BeanUtils.copyProperties(user, userSession);
            return userSession;
        }
    }




}
