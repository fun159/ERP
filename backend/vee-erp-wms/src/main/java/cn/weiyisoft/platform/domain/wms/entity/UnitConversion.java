package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2021-02-23
*/
@Entity
@Data
@Table(name="wms_unit_conversion")
public class UnitConversion implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * spuId
     */
    @Column(name = "spu_id")
    private Long spuId;

    /**
     * 单位
     */
    @Column(name = "unit")
    private String unit;

    /**
     * 转换
     */
    @Column(name = "conversion")
    private BigDecimal conversion;

    /**
     * 是否最小单位
     */
    @Column(name = "is_min")
    private Integer isMin;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}