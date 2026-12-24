package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-06
*/
@Entity
@Data
@Table(name="wms_income")
public class Income implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 业务单id
     */
    @Column(name = "relate_id")
    private Long relateId;

    /**
     * 业务单号
     */
    @Column(name = "relate_order_sn")
    private String relateOrderSn;

    /**
     * 业务单类型(0:销售收入)
     */
    @Column(name = "relate_type")
    private Integer relateType;

    /**
     * 资金账户id
     */
    @Column(name = "account_id")
    private Long accountId;

    /**
     * 资金账户名称
     */
    @Column(name = "account_name")
    private String accountName;

    /**
     * 收入金额
     */
    @Column(name = "occur_amount")
    private BigDecimal occurAmount;

    /**
     * 收入时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "occur_time")
    private Timestamp occurTime;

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