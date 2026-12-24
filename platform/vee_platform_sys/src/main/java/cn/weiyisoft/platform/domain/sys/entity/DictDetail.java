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
@Table(name="sys_dict_detail")
public class DictDetail implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 字典标签
     */
    @Column(name = "label",nullable = false)
    private String label;

    /**
     * 字典值
     */
    @Column(name = "value",nullable = false)
    private String value;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;

    /**
     * 字典id
     */
    @Column(name = "dict_id")
    private Long dictId;

    @Column(name = "tenant_id")
    private Long tenantId;


}