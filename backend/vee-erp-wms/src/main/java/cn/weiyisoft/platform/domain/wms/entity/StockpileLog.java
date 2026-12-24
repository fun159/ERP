package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-26
*/
@Entity
@Data
@Table(name="wms_stockpile_log")
public class StockpileLog implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 库存id
     */
    @Column(name = "stockpile_id")
    private Long stockpileId;

    /**
     * 仓库id
     */
    @Column(name = "storehouse_id")
    private Long storehouseId;

    /**
     * 仓库名称
     */
    @Column(name = "storehouse_name")
    private String storehouseName;

    /**
     * 商品id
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
     * 批次号
     */
    @Column(name = "batch_sn")
    private String batchSn;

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
     * 条码
     */
    @Column(name = "barcode")
    private String barcode;

    /**
     * 规格
     */
    @Column(name = "specification")
    private String specification;

    /**
     * 变更库存
     */
    @Column(name = "change_stock")
    private BigDecimal changeStock;

    /**
     * 变更后库存
     */
    @Column(name = "stock")
    private BigDecimal stock;

    /**
     * 增加_减少(0：减少，1：增加)
     */
    @Column(name = "operate_type")
    private Integer operateType;

    /**
     * 变更时间
     */
    @Column(name = "operate_time")
    private Timestamp operateTime;

    /**
     * 关联单据id
     */
    @Column(name = "relate_id")
    private Long relateId;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}