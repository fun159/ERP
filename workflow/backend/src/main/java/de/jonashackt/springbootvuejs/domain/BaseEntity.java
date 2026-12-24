package de.jonashackt.springbootvuejs.domain;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;
import lombok.Data;
import org.hibernate.annotations.TypeDef;
import org.hibernate.annotations.TypeDefs;

import javax.persistence.*;
import java.util.Date;
import java.util.Objects;

@MappedSuperclass
@TypeDefs({
        @TypeDef(name = "jsonb", typeClass = JsonBinaryType.class)
})
@Data
public class BaseEntity {
    @Column(nullable = false)
    private Long tenantId;

    private boolean enabled;

    private boolean deleted;

    //创建时间
    @Column(updatable = false)
    @org.hibernate.annotations.CreationTimestamp
    private Date createDate;

    //更新时间
    @org.hibernate.annotations.UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date updateDate;
}
