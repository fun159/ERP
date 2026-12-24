package de.jonashackt.springbootvuejs.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Type;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 表单
 */
@Data
@Entity
@Table(name = "forms")
@EqualsAndHashCode(callSuper = true)
public class FormBean extends LongIdEntity {
    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 200)
    private String description;

    //内置的表单模板
    private boolean inside;

    @Type(type = "jsonb")
    @Column(columnDefinition = "jsonb", nullable = false)
    private String metadata;

    @Type(type = "jsonb")
    @Column(columnDefinition = "jsonb")
    //表单显示属性
    private String formAttr;
}
