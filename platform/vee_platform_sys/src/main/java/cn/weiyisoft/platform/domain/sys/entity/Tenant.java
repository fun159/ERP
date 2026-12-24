package cn.weiyisoft.platform.domain.sys.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-17
*/
@Entity
@Data
@Table(name="sys_tenant")
public class Tenant implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 编码
     */
    @Column(name = "code")
    private String code;

    /**
     * 名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 公司logo
     */
    @Column(name = "logo")
    private String logo;

    /**
     * 行业id
     */
    @Column(name = "industry_id")
    private Long industryId;

    /**
     * 行业名称
     */
    @Column(name = "industry_name")
    private String industryName;

    /**
     * 地址
     */
    @Column(name = "address")
    private String address;

    /**
     * 公司电话
     */
    @Column(name = "company_phone")
    private String companyPhone;

    /**
     * 法人
     */
    @Column(name = "delegate")
    private String delegate;

    /**
     * 是否删除
     */
    @Column(name = "is_deleted")
    private Integer isDeleted;

    /**
     * 汇款账号
     */
    @Column(name = "pay_account")
    private String payAccount;

    /**
     * 是否体验账号(0：否，1：是)
     */
    @Column(name = "is_experience")
    private Integer isExperience;

    /**
     * 是否试用账号(0：否，1：是)
     */
    @Column(name = "is_trial")
    private Integer isTrial;

    /**
     * 试用过期时间
     */
    @Column(name = "expired_at")
    private Timestamp expiredAt;

    /**
     * 续费类型(1：按年，2：终身)
     */
    @Column(name = "pay_type")
    private Integer payType;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

    /**
     * 手机号
     */
    @Column(name = "mobile")
    private String mobile;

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
     * 店铺名称
     */
    @Column(name = "store_name")
    private String storeName;
}