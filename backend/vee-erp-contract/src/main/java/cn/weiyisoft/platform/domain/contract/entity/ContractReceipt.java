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
@Table(name="contract_contract_receipt")
public class ContractReceipt implements Serializable {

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
     * 本次收款金额
     */
    @Column(name = "receive_amount")
    private BigDecimal receiveAmount;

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