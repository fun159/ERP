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
@Table(name="contract_contract")
public class Contract implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 合同编号
     */
    @Column(name = "contract_sn")
    private String contractSn;

    /**
     * 合同名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 合同类别
     */
    @Column(name = "type")
    private Integer type;

    /**
     * 合同总金额
     */
    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    /**
     * 已收款金额
     */
    @Column(name = "payed_amount")
    private BigDecimal payedAmount;

    /**
     * 未收款金额
     */
    @Column(name = "should_pay_amount")
    private BigDecimal shouldPayAmount;

    /**
     * 负责部门id
     */
    @Column(name = "dept_id")
    private Long deptId;

    /**
     * 负责部门名称
     */
    @Column(name = "dept_name")
    private String deptName;

    /**
     * 负责人id
     */
    @Column(name = "user_id")
    private Long userId;

    /**
     * 负责人
     */
    @Column(name = "user_name")
    private String userName;

    /**
     * 合同甲方
     */
    @Column(name = "partya")
    private String partya;

    /**
     * 合同乙方
     */
    @Column(name = "partyb")
    private String partyb;

    /**
     * 甲方负责人
     */
    @Column(name = "partya_manager")
    private String partyaManager;

    /**
     * 甲方联系电话
     */
    @Column(name = "partya_phone")
    private String partyaPhone;

    /**
     * 乙方负责人
     */
    @Column(name = "partyb_manager")
    private String partybManager;

    /**
     * 乙方联系电话
     */
    @Column(name = "partyb_phome")
    private String partybPhome;

    /**
     * 收款期限
     */
    @Column(name = "receive_deadline")
    private String receiveDeadline;

    /**
     * 签定时间
     */
    @Column(name = "sign_time")
    private Timestamp signTime;

    /**
     * 合同内容
     */
    @Column(name = "contract_content")
    private String contractContent;

    /**
     * 联系电话
     */
    @Column(name = "phone")
    private String phone;

    /**
     * 状态
     */
    @Column(name = "status")
    private Integer status;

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


}