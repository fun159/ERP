package cn.weiyisoft.platform.domain.wms.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-28
*/
@Entity
@Data
@Table(name="wms_product_plan")
public class ProductPlan implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 生产单号
     */
    @Column(name = "order_sn")
    private String orderSn;

    /**
     * 生产员id
     */
    @Column(name = "producer_id")
    private Long producerId;

    /**
     * 生产员姓名
     */
    @Column(name = "producer")
    private String producer;

    /**
     * 计划时间
     */
    @Column(name = "plan_time")
    private Timestamp planTime;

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

    /**
     * 创建部门
     */
    @Column(name = "dept_id")
    private Long deptId;


    /**
     * 入库状态（0：未入库，1：已入库）
     */
    @Column(name = "inbound_status")
    private Integer inboundStatus;

    /**
     * 总总额
     */
    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    /**
     * 出库状态（0：未出库，1：已出库）
     */
    @Column(name = "outbound_status")
    private Integer outboundStatus;
}
