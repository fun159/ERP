package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-07-21
*/
@Entity
@Data
@Table(name="wms_inventory")
public class Inventory implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 盘点号
     */
    @Column(name = "inventory_sn")
    private String inventorySn;

    /**
     * 所在仓库
     */
    @Column(name = "storehouse_id",nullable = false)
    private Long storehouseId;

    /**
     * 仓库名称
     */
    @Column(name = "storehouse_name")
    private String storehouseName;

    /**
     * 0：已盘点，未调库， 1：已调库
     */
    @Column(name = "status")
    private Integer status;

    /**
     * 备注
     */
    @Column(name = "remark")
    private String remark;

    /**
     * 创建者
     */
    @Column(name = "createby")
    private String createby;

    /**
     * 创建时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "createdate")
    private Timestamp createdate;

    /**
     * 租户
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}