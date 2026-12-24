package cn.weiyisoft.platform.domain.contract.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-05-22
*/
@Entity
@Data
@Table(name="contract_contract_rent")
public class ContractRent implements Serializable {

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
     * 合同名称
     */
    @Column(name = "contract_name")
    private String contractName;

    /**
     * 年份
     */
    @Column(name = "year")
    private Integer year;

    /**
     * 月份
     */
    @Column(name = "month")
    private Integer month;

    /**
     * 名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 租金
     */
    @Column(name = "rent_amount")
    private BigDecimal rentAmount;

    /**
     * 水费
     */
    @Column(name = "warter_fee")
    private BigDecimal warterFee;

    /**
     * 电费
     */
    @Column(name = "electricity_fee")
    private BigDecimal electricityFee;

    /**
     * 日期(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "pay_time")
    private Timestamp payTime;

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

    /**
     * 热水费
     */
    @Column(name = "hot_water_fee")
    private BigDecimal hotWaterFee;

    /**
     * 税费
     */
    @Column(name = "tax_fee")
    private BigDecimal taxFee;

    /**
     * 物业管理费
     */
    @Column(name = "manager_fee")
    private BigDecimal managerFee;

    /**
     * 其他费用
     */
    @Column(name = "other_fee")
    private BigDecimal otherFee;

    /**
     * 合计
     */
    @Column(name = "total")
    private BigDecimal total;
}
