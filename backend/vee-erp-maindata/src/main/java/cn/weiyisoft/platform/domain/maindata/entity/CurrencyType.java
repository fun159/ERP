package cn.weiyisoft.platform.domain.maindata.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @description: 币种实体
 * @author: zhougx
 * @create: 2020-09-15 11:01
 **/
@Entity
@Data
@Table(name="maindata_currency_type")
public class CurrencyType implements Serializable {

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
     * 货币简写（如：CNY）
     */
    @Column(name = "currency_type")
    private String currencyType;

    /**
     * 币种标记
     */
    @Column(name = "currency_flag")
    private String currencyFlag;

    /**
     * 是否默认币种(0否 1是)
     */
    @Column(name = "is_default")
    private Integer isDefault;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;


    /**
     * 是否删除(0否 1是)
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
     * 汇率
     */
    @Column(name = "exchangerate")
    private BigDecimal exchangerate;
}
