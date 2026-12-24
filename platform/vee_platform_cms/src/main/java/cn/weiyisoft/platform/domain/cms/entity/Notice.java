package cn.weiyisoft.platform.domain.cms.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-03-05
*/
@Entity
@Data
@Table(name="cms_notice")
public class Notice implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 标题
     */
    @Column(name = "title")
    private String title;

    /**
     * 公告内容
     */
    @Column(name = "content")
    private String content;

    /**
     * 公告类型(0：全部人可收到，1：部分人收到)
     */
    @Column(name = "type")
    private Integer type;

    /**
     * 是否删除
     */
    @Column(name = "is_deleted")
    private Integer isDeleted;

    /**
     * 创建时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "create_time")
    private Timestamp createTime;

    /**
     * 更新时间(格式：yyyy-MM-dd HH:mm:ss)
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
     *  状态（0：草稿 1：启用）
     */
    @Column(name = "status")
    private Integer status;


    /**
     *  显示位置
     */
    @Column(name = "position_code")
    private String positionCode;



}