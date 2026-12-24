package cn.weiyisoft.platform.domain.gen.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
* @author lai
* @date 2019-06-16
*/
@Entity
@Data
@Table(name="sys_gen_config")
public class GenConfig implements Serializable {

    /**
     * ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 作者
     */
    @Column(name = "author")
    private String author;

    /**
     * 是否覆盖
     */
    @Column(name = "cover")
    private Boolean cover = false;

    /**
     * 模块名称
     */
    @Column(name = "module_name")
    private String moduleName;

    /**
     * 至于哪个包下
     */
    @Column(name = "pack")
    private String pack;

    /**
     * 前端代码生成的src路径
     */
    @Column(name = "path")
    private String path;

    @Column(name = "prefix")
    private String prefix;

    @Column(name = "domain_model")
    private String domainModel;

    @Column(name = "admin_api_model")
    private String adminApiModel;

    @Column(name = "client_api_model")
    private String clientApiModel;
}