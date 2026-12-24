package cn.weiyisoft.platform.domain.wf.entity;

import lombok.Data;
import javax.persistence.*;
import java.sql.Timestamp;
import java.io.Serializable;

/**
* @author lai
* @date 2020-04-08
*/
@Entity
@Data
@Table(name="wf_task_done")
public class TaskDone implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 用户id
     */
    @Column(name = "user_id")
    private Long userId;

    /**
     * 流程实例id
     */
    @Column(name = "process_instance_id")
    private String processInstanceId;

    /**
     * 任务id
     */
    @Column(name = "task_instance_id")
    private String taskInstanceId;


    /**
     * 流程名称
     */
    @Column(name = "process_instance_name")
    private String processInstanceName;

    /**
     * 到达时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "arrive_time")
    private Timestamp arriveTime;

    /**
     * 接收时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "receive_time")
    private Timestamp receiveTime;

    /**
     * 处理时间(格式：yyyy-MM-dd HH:mm:ss)
     */
    @Column(name = "handle_time")
    private Timestamp handleTime;

    /**
     * 是否已接收
     */
    @Column(name = "is_received")
    private Integer isReceived;

    /**
     * 审批意见
     */
    @Column(name = "approval_comment")
    private String approvalComment;

    /**
     * 是否同意
     */
    @Column(name = "is_agreed")
    private Integer isAgreed;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;

    /**
     * 页面连接
     */
    @Column(name = "url")
    private String url;

    /**
     * 单号
     */
    @Column(name = "order_sn")
    private String orderSn;

    /**
     * 节点名称
     */
    @Column(name = "task_name")
    private String taskName;
}