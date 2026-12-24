package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.io.Serializable;

/**
* @author lai
* @date 2020-02-22
*/
@Entity
@Data
@Table(name="wms_spu_attribute")
public class SpuAttribute implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 商品id
     */
    @Column(name = "spu_id")
    private Long spuId;

    /**
     * 属性定义id
     */
    @Column(name = "attribute_def_id")
    private Long attributeDefId;

    /**
     * 属性类型（0：文本，1：textarea，2：日期，3：金额，4：数字）
     */
    @Column(name = "attribute_type")
    private Integer attributeType;

    /**
     * 商品属性名
     */
    @Column(name = "attribute_name")
    private String attributeName;

    /**
     * 文本属性值
     */
    @Column(name = "text_value")
    private String textValue;

    /**
     * 日期属性值
     */
    @Column(name = "datetime_value")
    private Timestamp datetimeValue;

    /**
     * 金额属性值
     */
    @Column(name = "amount_value")
    private BigDecimal amountValue;

    /**
     * 数字属性值
     */
    @Column(name = "number_value")
    private Integer numberValue;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}