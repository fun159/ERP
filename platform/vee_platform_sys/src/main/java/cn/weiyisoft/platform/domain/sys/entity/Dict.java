package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
* @author lai
* @date 2019-06-14
*/
@Entity
@Data
@Table(name="sys_dict")
public class Dict implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 字典名称
     */
    @Column(name = "name",nullable = false)
    private String name;

    /**
     * 描述
     */
    @Column(name = "remark")
    private String remark;

    @Column(name = "tenant_id")
    private Long tenantId;

}