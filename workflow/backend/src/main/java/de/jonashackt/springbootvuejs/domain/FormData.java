package de.jonashackt.springbootvuejs.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Type;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 表单数据
 */
@Data
@Entity
@Table(name = "form_data")
@EqualsAndHashCode(callSuper = true)
public class FormData extends LongIdEntity {
    @Column(length = 64)
    private String processInstanceId;

    @Column(length = 64)
    private String taskId;

    @Column(nullable = false)
    private Long formId;

    @Type(type = "jsonb")
    @Column(columnDefinition = "jsonb", nullable = false)
    private String formData;
}
