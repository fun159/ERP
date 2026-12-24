package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-06
*/
@Entity
@Data
@Table(name="wms_outbound")
public class Outbound implements Serializable {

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
     * 业务单类型（1：销售出库）
     */
    @Column(name = "relate_type")
    private Integer relateType;

    /**
     * 仓库id
     */
    @Column(name = "storehouse_id")
    private Long storehouseId;

    /**
     * 入库时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "occour_time")
    private Timestamp occourTime;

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
}