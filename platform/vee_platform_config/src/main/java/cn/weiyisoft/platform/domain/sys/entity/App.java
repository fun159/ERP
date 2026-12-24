package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-25
*/
@Entity
@Data
@Table(name="sys_app")
public class App implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 应用名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 应用编码
     */
    @Column(name = "app_code",unique = true)
    private String appCode;

    /**
     * 私钥
     */
    @Column(name = "secret")
    private String secret;

    /**
     * 状态   0：禁用   1：启用
     */
    @Column(name = "status")
    private Integer status;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private Timestamp createTime;

    /**
     * 更新时间
     */
    @Column(name = "update_time",nullable = false)
    private Timestamp updateTime;

    /**
     * 创建人
     */
    @Column(name = "create_user_name")
    private String createUserName;

    /**
     * 更新人
     */
    @Column(name = "update_user_name")
    private String updateUserName;
}