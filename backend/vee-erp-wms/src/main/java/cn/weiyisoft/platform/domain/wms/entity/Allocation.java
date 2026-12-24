package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
* @author lhs
* @date 2020-12-05
*/
@Entity
@Data
@Table(name="wms_allocation")
public class Allocation implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 移出仓库id
     */
    @Column(name = "out_storehouse_id")
    private Long outStorehouseId;

    /**
     * 移出仓库名称
     */
    @Column(name = "out_storehouse_name")
    private String outStorehouseName;

    /**
     * 移入仓库id
     */
    @Column(name = "in_storehouse_id")
    private Long inStorehouseId;

    /**
     * 移入仓库名称
     */
    @Column(name = "in_storehouse_name")
    private String inStorehouseName;

    /**
     * 调拨数量
     */
    @Column(name = "allocation")
    private BigDecimal allocation;

    /**
     * 调拨原因
     */
    @Column(name = "allocation_reason")
    private String allocationReason;

    /**
     * 调拨时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "allocation_time")
    private Timestamp allocationTime;

    /**
     * 调拨人id
     */
    @Column(name = "allocation_user_id")
    private Long allocationUserId;

    /**
     * 调拨人姓名
     */
    @Column(name = "allocation_user_name")
    private String allocationUserName;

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
}