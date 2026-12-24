package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-07-21
*/
@Entity
@Data
@Table(name="wms_inventory_detail")
public class InventoryDetail implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 盘点号
     */
    @Column(name = "inventory_sn")
    private String inventorySn;

    /**
     * 盘点id
     */
    @Column(name = "inventory_id")
    private Long inventoryId;

    /**
     * 所在仓库
     */
    @Column(name = "storehouse_id",nullable = false)
    private Long storehouseId;

    /**
     * 仓库名称
     */
    @Column(name = "storehouse_name")
    private String storehouseName;

    /**
     * spu_id
     */
    @Column(name = "spu_id")
    private Long spuId;

    /**
     * 货号
     */
    @Column(name = "goods_sn")
    private String goodsSn;

    /**
     * 商品名称
     */
    @Column(name = "goods_name")
    private String goodsName;

    /**
     * 条码
     */
    @Column(name = "barcode")
    private String barcode;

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
     * 盘点数量1
     */
    @Column(name = "quantity1")
    private BigDecimal quantity1;

    /**
     * 单位1
     */
    @Column(name = "unit1")
    private String unit1;

    /**
     * 盘点数量2
     */
    @Column(name = "quantity2")
    private BigDecimal quantity2;

    /**
     * 单位2
     */
    @Column(name = "unit2")
    private String unit2;

    /**
     * 原库存
     */
    @Column(name = "origin_quantity")
    private BigDecimal originQuantity;

    /**
     * 盘盈/盘亏数量
     */
    @Column(name = "different")
    private BigDecimal different;

    /**
     * 销售盘盈/亏金额
     */
    @Column(name = "sales_diff")
    private BigDecimal salesDiff;

    /**
     * 成本盘盈/亏金额
     */
    @Column(name = "cost_diff")
    private BigDecimal costDiff;

    /**
     * 1：盘盈 0： 盘亏
     */
    @Column(name = "type")
    private Integer type;

    /**
     * 租户
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}