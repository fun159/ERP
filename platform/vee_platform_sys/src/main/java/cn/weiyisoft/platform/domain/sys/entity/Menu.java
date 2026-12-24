package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.sql.Timestamp;

/**
* @author lai
* @date 2019-03-29
*/
@Entity
@Data
@Table(name="sys_menu")
public class Menu implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 父菜单ID，一级菜单为0
     */
    @Column(name = "pid")
    private Long pid;

    /**
     * 菜单名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private Timestamp createTime;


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
     * 是否为外链 true/false
     */
    @Column(name = "is_frame")
    private Integer isFrame;

    /**
     * 组件
     */
    @Column(name = "component")
    private String component;

    /**
     * 菜单URL
     */
    @Column(name = "path")
    private String path;
    /**
     * 菜单图标
     */
    @Column(name = "icon")
    private String icon;


    @Column(name = "sort_by")
    @NotNull
    private Long sortBy;


    @Column(columnDefinition = "bit(1) default 0")
    private Boolean cache;

    @Column(name = "hidden")
    private Boolean hidden;

    // 类型
    @Column(name = "type")
    private Integer type;

    // 权限
    @Column(name = "permission")
    private String permission;


    @Column(unique = true,name = "component_name")
    private String componentName;


    // 表单定义id
    @Column(unique = true,name = "form_def_id")
    private Long formDefId;


}