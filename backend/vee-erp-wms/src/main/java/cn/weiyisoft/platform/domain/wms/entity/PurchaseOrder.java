package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-03
*/
@Entity
@Data
@Table(name="wms_purchase_order")
public class PurchaseOrder implements Serializable {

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
     * 采购员id
     */
    @Column(name = "user_id")
    private Long userId;

    /**
     * 采购员姓名
     */
    @Column(name = "user_name")
    private String userName;

    /**
     * 采购时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "occur_time")
    private Timestamp occurTime;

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
     * 状态
     */
    @Column(name = "status")
    private Integer status;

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
     * 批次号
     */
    @Column(name = "batch_sn")
    private String batchSn;


    /**
     * 付款状态（0：未付款，1：已 付款）
     */
    @Column(name = "payment_status")
    private Integer paymentStatus;


    /**
     * 入库状态（0：未入库，1：已入库）
     */
    @Column(name = "inbound_status")
    private Integer inboundStatus;

    /**
     * 订单总额
     */
    @Column(name = "total_amount")
    private BigDecimal totalAmount;
    /**
     * 已付款总额
     */
    @Column(name = "payed_amount")
    private BigDecimal payedAmount;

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
}
