package cn.weiyisoft.platform.domain.maindata.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
* @author lai
* @date 2020-02-19
*/
@Entity
@Data
@Table(name="maindata_capital_account_log")
public class CapitalAccountLog implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 账户id
     */
    @Column(name = "account_id")
    private Long accountId;

    /**
     * 账户名称
     */
    @Column(name = "account_name")
    private String accountName;

    /**
     * 账户类型
     */
    @Column(name = "account_type")
    private Integer accountType;

    /**
     * 变更金额
     */
    @Column(name = "change_amount")
    private BigDecimal changeAmount;

    /**
     * 变更后余额
     */
    @Column(name = "balance")
    private BigDecimal balance;

    /**
     * 增加_减少
     */
    @Column(name = "operate_type")
    private Integer operateType;

    /**
     * 操作时间
     */
    @Column(name = "operate_time")
    private Timestamp operateTime;

    /**
     * 关联单据id
     */
    @Column(name = "relate_id")
    private Long relateId;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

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
     * 币种id
     */
    @Column(name = "currency_type_id")
    private Long currencyTypeId;
}
