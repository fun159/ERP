package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-03
*/
@Entity
@Data
@Table(name="wms_purchase_detail")
public class PurchaseDetail implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 名称
     */
    @Column(name = "order_id")
    private Long orderId;

    /**
     * 采购单单号
     */
    @Column(name = "order_sn")
    private String orderSn;

    /**
     * 商品id
     */
    @Column(name = "spu_id")
    private Long spuId;

    /**
     * 商品名称
     */
    @Column(name = "goods_name")
    private String goodsName;

    /**
     * 单位
     */
    @Column(name = "goods_unit")
    private String goodsUnit;

    /**
     * sku_sn
     */
    @Column(name = "sku_sn")
    private String skuSn;

    /**
     * 规格
     */
    @Column(name = "specification")
    private String specification;

    /**
     * 采购价格
     */
    @Column(name = "price")
    private BigDecimal price;

    /**
     * 采购数量
     */
    @Column(name = "quantity")
    private BigDecimal quantity;

    /**
     * 已入库数量
     */
    @Column(name = "inbound_quantity")
    private BigDecimal inboundQuantity;

    /**
     * 生产工艺
     */
    @Column(name = "technology")
    private String technology;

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
     * 外币价格
     */
    @Column(name = "foreign_price")
    private BigDecimal foreignPrice;
}
