package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
* @author lai
* @date 2020-04-28
*/
@Entity
@Data
@Table(name="sys_tenant_menu")
public class TenantMenu implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;

    /**
     * 菜单id
     */
    @Column(name = "menu_id")
    private Long menuId;
}