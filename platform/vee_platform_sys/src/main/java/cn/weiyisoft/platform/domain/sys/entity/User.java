package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2019-04-01
*/
@Entity
@Data
@Table(name="sys_user")
public class User implements Serializable {
    private static final long serialVersionUID = 1L;


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;


    /**
     * 登陆账号
     */
    @Column(name = "user_name",unique = true,nullable = false)
    private String userName;

    /**
     * 密码
     */
    @Column(name = "password")
    private String password;

    /**
     * 邮箱
     */
    @Column(name = "email")
    private String email;

    /**
     * 手机号
     */
    @Column(name = "phone")
    private String phone;

    /**
     * 状态  0：禁用   1：启用
     */
    @Column(name = "is_enabled")
    private Integer isEnabled;

    private String avatar;


    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private Timestamp createTime;


    @Column(name = "tenant_id")
    private Long tenantId;



    @Transient
    private String tenantName;


    /**
     * 首字母拼音
     */
    @Column(name = "first_pinyin")
    private String firstPinyin;

    /**
     * 全拼音
     */
    @Column(name = "full_pinyin")
    private String fullPinyin;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;

    /**
     * 部门id
     */
    @Column(name = "dept_id")
    private Long deptId;


    /**
     * 真实姓名
     */
    @Column(name = "real_name")
    private String realName;


    /**
     * 微信Open Id
     */
    @Column(name = "open_id")
    private String openId;

    public String getRealNameOrElseUserName() {
        if (StringUtils.isNotBlank(this.realName)) {
            return this.realName;
        }

        return this.userName;
    }
}