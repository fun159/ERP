package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.io.Serializable;

/**
* @author lai
* @date 2020-04-09
*/
@Entity
@Data
@Table(name="wms_order_relation")
public class OrderRelation implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 源订单号
     */
    @Column(name = "source_order_sn")
    private String sourceOrderSn;

    /**
     * 关联订单号
     */
    @Column(name = "relate_order_sn")
    private String relateOrderSn;

    /**
     * 类型（1：销售_生产计划，2：生产计划_采购, 3:销售_采购）
     */
    @Column(name = "type")
    private Integer type;

    /**
     * 商户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}