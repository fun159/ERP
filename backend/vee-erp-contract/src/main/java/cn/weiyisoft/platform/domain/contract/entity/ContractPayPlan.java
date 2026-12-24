package cn.weiyisoft.platform.domain.contract.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-27
*/
@Entity
@Data
@Table(name="contract_contract_pay_plan")
public class ContractPayPlan implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 合同id
     */
    @Column(name = "contract_id")
    private Long contractId;

    /**
     * 合同编号
     */
    @Column(name = "contract_sn")
    private String contractSn;

    /**
     * 计划名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 结算比例
     */
    @Column(name = "settlement_rate")
    private BigDecimal settlementRate;

    /**
     * 结算金额
     */
    @Column(name = "settlement_amount")
    private BigDecimal settlementAmount;

    /**
     * 收付方式(0：收款，1：付款)
     */
    @Column(name = "pay_type")
    private Integer payType;

    /**
     * 结算日期
     */
    @Column(name = "settlement_time")
    private Timestamp settlementTime;

    /**
     * 结算方式（0：现金，1：银行卡）
     */
    @Column(name = "settlement_type")
    private Integer settlementType;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;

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
}