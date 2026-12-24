package cn.weiyisoft.platform.domain.sys.entity;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
* @author lai
* @date 2019-06-25
*/
@Entity
@Data
@Table(name="sys_admin_log")
public class AdminLog implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "description")
    private String description;

    @Column(name = "exception_detail")
    private String exceptionDetail;

    @Column(name = "log_type")
    private String logType;

    @Column(name = "method")
    private String method;

    @Column(name = "params")
    private String params;

    @Column(name = "request_ip")
    private String requestIp;

    @Column(name = "time")
    private Long time;

    @Column(name = "create_user_name")
    private String createUserName;

    @Column(name = "tenant_id")
    private Long tenantId;
}