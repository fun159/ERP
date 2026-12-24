package de.jonashackt.springbootvuejs.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.io.File;

@Data
@Entity
@Table(name = "files")
@EqualsAndHashCode(callSuper = true)
public class FileBean extends BaseEntity {
    @Id
    @Column(length = 200)
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    private String id;

    @Column(length = 100)
    private String name;

    @Transient
    private File storeFile;
}
