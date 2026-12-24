package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-22
*/
@Entity
@Data
@Table(name="wms_sku")
public class Sku implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * sku_sn
     */
    @Column(name = "sku_sn")
    private String skuSn;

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
     * 售价
     */
    @Column(name = "retail_price")
    private BigDecimal retailPrice;

    /**
     * 进价
     */
    @Column(name = "buy_price")
    private BigDecimal buyPrice;

    /**
     * 批发价
     */
    @Column(name = "batch_price")
    private BigDecimal batchPrice;

    /**
     * 重量
     */
    @Column(name = "weight")
    private BigDecimal weight;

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
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;

    /**
     * 库存预警阈值
     */
    @Column(name = "alert_stock_threshold")
    private BigDecimal alertStockThreshold;
}
