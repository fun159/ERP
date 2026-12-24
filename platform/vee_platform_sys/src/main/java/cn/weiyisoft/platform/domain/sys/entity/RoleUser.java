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
@Table(name="sys_role_user")
public class RoleUser implements Serializable {

    /**
     * 用户ID
     */
    @Column(name = "user_id",nullable = false)
    private Long userId;

    /**
     * 角色ID
     */
    @Column(name = "role_id",nullable = false)
    private Long roleId;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;


    @Column(name = "tenant_id")
    private Long tenantId;
}