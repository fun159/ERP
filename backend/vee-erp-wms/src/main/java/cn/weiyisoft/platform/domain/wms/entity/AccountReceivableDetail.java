package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-18
*/
@Entity
@Data
@Table(name="wms_account_receivable_detail")
public class AccountReceivableDetail implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 客户id
     */
    @Column(name = "customer_id")
    private Long customerId;

    /**
     * 客户名称
     */
    @Column(name = "customer_name")
    private String customerName;

    /**
     * 业务员id
     */
    @Column(name = "sales_id")
    private Long salesId;

    /**
     * 业务员
     */
    @Column(name = "sales_user_name")
    private String salesUserName;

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
     * 订单编号
     */
    @Column(name = "order_sn")
    private String orderSn;

    /**
     * 订单日期(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "order_date_time")
    private Timestamp orderDateTime;

    /**
     * 应收日期(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "receivable_date_time")
    private Timestamp receivableDateTime;

    /**
     * 数期(天)
     */
    @Column(name = "perio_days")
    private Integer perioDays;

    /**
     * 本期销货
     */
    @Column(name = "sales_amount")
    private BigDecimal salesAmount;

    /**
     * 调账
     */
    @Column(name = "adjust_account")
    private BigDecimal adjustAccount;

    /**
     * 剩余额度
     */
    @Column(name = "remain_amount")
    private BigDecimal remainAmount;

    /**
     * 超欠款期
     */
    @Column(name = "over_period_days")
    private Integer overPeriodDays;

    /**
     * 账期(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "account_period")
    private Timestamp accountPeriod;

    /**
     * 本期收款
     */
    @Column(name = "current_receive")
    private BigDecimal currentReceive;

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