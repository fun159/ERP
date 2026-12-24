package cn.weiyisoft.platform.domain.maindata.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2021-01-22
*/
@Entity
@Data
@Table(name="maindata_company")
public class Company implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 公司名称
     */
    @Column(name = "name")
    private String name;

    /**
     * logo
     */
    @Column(name = "logo")
    private String logo;

    /**
     * 电话
     */
    @Column(name = "phone")
    private String phone;

    /**
     * 传真
     */
    @Column(name = "fax")
    private String fax;

    /**
     * 微信
     */
    @Column(name = "weixin")
    private String weixin;

    /**
     * 邮箱
     */
    @Column(name = "email")
    private String email;

    /**
     * 网址
     */
    @Column(name = "website")
    private String website;

    /**
     * 地址
     */
    @Column(name = "address")
    private String address;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;

    /**
     * 是否删除
     */
    @Column(name = "is_deleted")
    private Integer isDeleted;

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
     * 创建时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "create_time")
    private Timestamp createTime;

    /**
     * 更新时间(格式：yyyy-MM-dd HH:mm:ss)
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

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;

    /**
     * 创建部门
     */
    @Column(name = "dept_id")
    private String deptId;
}