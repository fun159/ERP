package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2019-03-28
*/
@Entity
@Data
@Table(name="sys_role")
public class Role implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;


    /**
     * 角色名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;


    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private Timestamp createTime;

    @Column(name = "tenant_id")
    private Long tenantId;


    /**
     * 层级（0：平台级别，1：商户管理员级别，2：商户普通角色）
     */
    @Column(name = "level")
    private Integer level;

    /**
     * 是否只读(0：否，1：是)
     */
    @Column(name = "is_readonly")
    private Integer isReadonly;


}