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
@Table(name="wms_stockpile")
public class Stockpile implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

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
     * 批次时间
     */
    @Column(name = "batch_time")
    private Timestamp batchTime;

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
     * 库存
     */
    @Column(name = "stock")
    private BigDecimal stock;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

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