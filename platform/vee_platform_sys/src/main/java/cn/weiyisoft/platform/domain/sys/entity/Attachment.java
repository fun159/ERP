package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-05-22
*/
@Entity
@Data
@Table(name="sys_attachment")
public class Attachment implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 关联类型(0:租金附件)
     */
    @Column(name = "relate_type")
    private Integer relateType;

    /**
     * 关联id
     */
    @Column(name = "relate_id")
    private Long relateId;

    /**
     * 附件名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 附件url
     */
    @Column(name = "url")
    private String url;

    /**
     * 附件类型（img, video, file）
     */
    @Column(name = "media_type")
    private String mediaType;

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
}