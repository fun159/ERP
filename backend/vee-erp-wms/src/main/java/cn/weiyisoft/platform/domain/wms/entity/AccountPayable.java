package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-19
*/
@Entity
@Data
@Table(name="wms_account_payable")
public class AccountPayable implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 供应商id
     */
    @Column(name = "supplier_id")
    private Long supplierId;

    /**
     * 供应商名称
     */
    @Column(name = "supplier_name")
    private String supplierName;

    /**
     * 采购员id
     */
    @Column(name = "purchaser_id")
    private Long purchaserId;

    /**
     * 采购员
     */
    @Column(name = "purchaser_user_name")
    private String purchaserUserName;

    /**
     * 负责人
     */
    @Column(name = "contact_user_name")
    private String contactUserName;

    /**
     * 联系方式
     */
    @Column(name = "contact_phone")
    private String contactPhone;

    /**
     * 数期
     */
    @Column(name = "period_months")
    private Integer periodMonths;

    /**
     * 月初欠款
     */
    @Column(name = "open_balance")
    private BigDecimal openBalance;

    /**
     * 月终欠款
     */
    @Column(name = "close_balance")
    private BigDecimal closeBalance;

    /**
     * 本期采购
     */
    @Column(name = "purchase_amount")
    private BigDecimal purchaseAmount;

    /**
     * 调账
     */
    @Column(name = "adjust_account")
    private BigDecimal adjustAccount;

    /**
     * 本期应付
     */
    @Column(name = "current_payable")
    private BigDecimal currentPayable;

    /**
     * 2月内应付
     */
    @Column(name = "two_month_payable")
    private BigDecimal twoMonthPayable;

    /**
     * 3月内应付
     */
    @Column(name = "three_month_payable")
    private BigDecimal threeMonthPayable;

    /**
     * 超欠款期
     */
    @Column(name = "over_period_month")
    private Integer overPeriodMonth;

    /**
     * 账期(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "account_period")
    private Timestamp accountPeriod;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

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
}