package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-04
*/
@Entity
@Data
@Table(name="wms_sales_order")
public class SalesOrder implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 单号
     */
    @Column(name = "order_sn")
    private String orderSn;

    /**
     * 销售员id
     */
    @Column(name = "user_id")
    private Long userId;

    /**
     * 销售员姓名
     */
    @Column(name = "user_name")
    private String userName;

    /**
     * 销售时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "occur_time")
    private Timestamp occurTime;

    /**
     * 关联合同id
     */
    @Column(name = "relate_contract_id")
    private Long relateContractId;

    /**
     * 关联合同名称
     */
    @Column(name = "relate_contract_name")
    private String relateContractName;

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
     * 是否中间商
     */
    @Column(name = "is_middleman")
    private Integer isMiddleman;

    /**
     * 中间商id
     */
    @Column(name = "middleman_id")
    private Long middlemanId;

    /**
     * 是否有外贸公司
     */
    @Column(name = "is_foreign_trade_cop")
    private Integer isForeignTradeCop;

    /**
     * 外贸公司名称
     */
    @Column(name = "foreign_trade_cop_name")
    private String foreignTradeCopName;

    /**
     * 中间商名称
     */
    @Column(name = "middleman_name")
    private String middlemanName;

    /**
     * 外贸公司id
     */
    @Column(name = "foreign_trade_cop_id")
    private Long foreignTradeCopId;

    /**
     * 状态
     */
    @Column(name = "status")
    private Integer status;

    /**
     * 出库状态（0：未出库，1：已出库）
     */
    @Column(name = "outbound_status")
    private Integer outboundStatus;

    /**
     * 收款状态（0：未收款，1：已收款）
     */
    @Column(name = "payment_status")
    private Integer paymentStatus;

    /**
     * 订单总额
     */
    @Column(name = "total_amount")
    private BigDecimal totalAmount;
    /**
     * 已收款总额
     */
    @Column(name = "payed_amount")
    private BigDecimal payedAmount;


    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;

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
     * 创建部门
     */
    @Column(name = "dept_id")
    private Long deptId;

    /**
     * 币种id
     */
    @Column(name = "currency_type_id")
    private Long currencyTypeId;

    /**
     * 汇率
     */
    @Column(name = "exchangerate")
    private BigDecimal exchangerate;

    /**
     * 仓库id
     */
    @Column(name = "storehouse_id")
    private Long storehouseId;

    /**
     * 公司id
     */
    @Column(name = "company_id")
    private Long companyId;


    /**
     * 付款天数
     */
    @Column(name = "pay_day")
    private Integer payDay;


    /**
     * 包装数量
     */
    @Column(name = "pack_number")
    private Integer packNumber;

    /**
     * 签收时间
     */
    @Column(name = "sign_time")
    private Timestamp signTime;

    /**
     * 签收人
     */
    @Column(name = "sign_user_name")
    private String signUserName;






}
