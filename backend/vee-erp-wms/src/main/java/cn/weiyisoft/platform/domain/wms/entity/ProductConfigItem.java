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
* @date 2020-02-26
*/
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name="wms_product_config_item")
public class ProductConfigItem implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 配置id
     */
    @Column(name = "config_id")
    private Long configId;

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
     * 数量
     */
    @Column(name = "quantity")
    private BigDecimal quantity;

    /**
     * 工艺
     */
    @Column(name = "technology")
    private String technology;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}