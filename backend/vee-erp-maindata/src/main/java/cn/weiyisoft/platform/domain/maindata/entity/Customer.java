package cn.weiyisoft.platform.domain.maindata.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-18
*/
@Entity
@Data
@Table(name="maindata_customer")
public class Customer implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 联络人
     */
    @Column(name = "contact_people")
    private String contactPeople;

    /**
     * 电话
     */
    @Column(name = "phone")
    private String phone;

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
     * 授信额
     */
    @Column(name = "credit_amount")
    private BigDecimal creditAmount;

    /**
     * 地址
     */
    @Column(name = "address")
    private String address;

    /**
     * 状态(0:禁用，1：启用)
     */
    @Column(name = "status")
    private Integer status;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

    /**
     * 等级(1：一般客户，2：中级客户，3：大客户，4：vip客户)
     */
    @Column(name = "level")
    private Integer level;

    /**
     * 类型（0：最终客户，1：中间商，2：外贸公司）
     */
    @Column(name = "type")
    private Integer type;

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


    /**
     * 数期
     */
    @Column(name = "account_period")
    private Integer accountPeriod;


    /**
     * 客户归属（0：公司，2：员工）
     */
    @Column(name = "belong")
    private Integer belong;



    /**
     * 所属销售员id
     */
    @Column(name = "sales_id")
    private Long salesId;
}