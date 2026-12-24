package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;
import javax.persistence.*;
import java.io.Serializable;

/**
* @author lai
* @date 2020-05-25
*/
@Entity
@Data
@Table(name="sys_area")
public class Area implements Serializable {

    /**
     * ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 父id
     */
    @Column(name = "pid")
    private Long pid;

    /**
     * 简称
     */
    @Column(name = "shortname")
    private String shortname;

    /**
     * 名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 全称
     */
    @Column(name = "merger_name")
    private String mergerName;

    /**
     * 层级 0 1 2 省市区县
     */
    @Column(name = "level")
    private Integer level;

    /**
     * 拼音
     */
    @Column(name = "pinyin")
    private String pinyin;

    /**
     * 长途区号
     */
    @Column(name = "code")
    private String code;

    /**
     * 邮编
     */
    @Column(name = "zip_code")
    private String zipCode;

    /**
     * 首字母
     */
    @Column(name = "first")
    private String first;

    /**
     * 经度
     */
    @Column(name = "lng")
    private String lng;

    /**
     * 纬度
     */
    @Column(name = "lat")
    private String lat;

    /**
     * 是否叶子（0：否，1：是）
     */
    @Column(name = "is_leaf")
    private Integer isLeaf;
}