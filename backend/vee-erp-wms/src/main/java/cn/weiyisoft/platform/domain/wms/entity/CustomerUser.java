package cn.weiyisoft.platform.domain.wms.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;

/**
 * @author zhougaoxu
 * @date 2020-09-14
 */
@Entity
@Data
@Table(name="wms_customer_user")
public class CustomerUser implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 客户id
     */
    @Column(name = "customer_id")
    private Long customerId;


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
