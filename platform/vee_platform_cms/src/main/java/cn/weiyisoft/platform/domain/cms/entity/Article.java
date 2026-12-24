package cn.weiyisoft.platform.domain.cms.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-07
*/
@Entity
@Data
@Table(name="cms_article")
public class Article implements Serializable {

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
     * 显示位置
     */
    @Column(name = "position_code")
    private String positionCode;

    /**
     * 标题
     */
    @Column(name = "title")
    private String title;

    /**
     * 列表图
     */
    @Column(name = "list_img")
    private String listImg;

    /**
     * 内容
     */
    @Column(name = "content")
    private String content;

    /**
     * 状态（0：草稿，1：发布）
     */
    @Column(name = "status")
    private Integer status;

    /**
     * 排序
     */
    @Column(name = "sort_by")
    private Integer sortBy;

    /**
     * 创建时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "create_time")
    private Timestamp createTime;

    /**
     * 修改时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "update_time",nullable = false)
    private Timestamp updateTime;

    /**
     * 是否删除
     */
    @Column(name = "is_deleted")
    private String isDeleted;

    /**
     * 语言
     */
    @Column(name = "lan")
    private String lan;

    /**
     * 摘要
     */
    @Column(name = "abstract_info")
    private String abstractInfo;

    /**
     *  是否推荐
     */
    @Column(name = "is_recommend")
    private Integer isRecommend;

    /**
     * 发布者id
     */
    @Column(name = "publisher_member_id")
    private Long publisherMemberId;

}