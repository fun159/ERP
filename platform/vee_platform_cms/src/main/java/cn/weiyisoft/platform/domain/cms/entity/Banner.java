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
@Table(name="cms_banner")
public class Banner implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 商户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;

    /**
     * 显示位置
     */
    @Column(name = "position_code")
    private String positionCode;

    /**
     * banner名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 跳转连接
     */
    @Column(name = "url")
    private String url;

    /**
     * 图片
     */
    @Column(name = "img")
    private String img;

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
     * 备注
     */
    @Column(name = "remarks")
    private String remarks;

    /**
     * 语言
     */
    @Column(name = "lan")
    private String lan;

    /**
     * 媒体类型(img,video,audio)
     */
    @Column(name = "media_type")
    private String mediaType;

    /**
     * 视频展示图片
     */
    @Column(name = "video_preview_img")
    private String videoPreviewImg;


}