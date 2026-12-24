package cn.weiyisoft.platform.domain.wms.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-28
*/
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name="wms_product_plan_material")
public class ProductPlanMaterial implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 计划单号
     */
    @Column(name = "order_sn")
    private String orderSn;

    /**
     * 计划明细id
     */
    @Column(name = "plan_item_id")
    private Long planItemId;

    /**
     * 原材料名称
     */
    @Column(name = "goods_name")
    private String goodsName;

    /**
     * 原材料id
     */
    @Column(name = "spu_id")
    private Long spuId;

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
     * 单位
     */
    @Column(name = "goods_unit")
    private String goodsUnit;

    /**
     * 标准数量
     */
    @Column(name = "standard_quantity")
    private BigDecimal standardQuantity;

    /**
     * 添加量
     */
    @Column(name = "add_quantity")
    private BigDecimal addQuantity;

    /**
     * 生产工艺
     */
    @Column(name = "technology")
    private String technology;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;

    /**
     * 库存
     */
    @Column(name = "stock")
    private BigDecimal stock;


    /**
     * 采购量
     */
    @Column(name = "purchase_quantity")
    private BigDecimal purchaseQuantity;

    /**
     * 已出库数量
     */
    @Column(name = "outbound_quantity")
    private BigDecimal outboundQuantity;

}