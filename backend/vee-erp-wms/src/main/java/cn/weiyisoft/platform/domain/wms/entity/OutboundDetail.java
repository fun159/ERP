package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-06
*/
@Entity
@Data
@Table(name="wms_outbound_detail")
public class OutboundDetail implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 出库单id
     */
    @Column(name = "outbound_id")
    private Long outboundId;

    /**
     * 出库单号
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
     * 货号
     */
    @Column(name = "goods_sn")
    private String goodsSn;

    /**
     * 单位
     */
    @Column(name = "goods_unit")
    private String goodsUnit;

    /**
     * 数量
     */
    @Column(name = "quantity")
    private BigDecimal quantity;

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
     * 仓库id
     */
    @Column(name = "storehouse_id")
    private Long storehouseId;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}