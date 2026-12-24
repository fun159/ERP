package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;

/**
 * @description: 仓库人员实体
 * @author: zhougx
 * @create: 2020-09-15 09:24
 **/
@Entity
@Data
@Table(name="wms_storehouse_user")
public class StorehouseUser implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 仓库id
     */
    @Column(name = "storehouse_id")
    private Long storehouseId;


    /**
     * 人员id
     */
    @Column(name = "user_id")
    private Long userId;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private Timestamp createTime;
    /**
     * 更新时间
     */
    @Column(name = "update_time",nullable = false)
    private Timestamp updateTime;
    /**
     * 创建人
     */
    @Column(name = "create_user_name")
    private String createUserName;
    /**
     * 更新人
     */
    @Column(name = "update_user_name")
    private String updateUserName;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
    /**
     * 创建部门
     */
    @Column(name = "dept_id")
    private Long deptId;

}
