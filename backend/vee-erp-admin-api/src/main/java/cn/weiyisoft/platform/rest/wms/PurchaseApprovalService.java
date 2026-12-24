package cn.weiyisoft.platform.rest.wms;

import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.domain.sys.service.RoleUserService;
import cn.weiyisoft.platform.domain.wf.dto.taskDone.TaskDoneQueryDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoDto;
import cn.weiyisoft.platform.domain.wf.dto.taskTodo.TaskTodoQueryDto;
import cn.weiyisoft.platform.domain.wf.entity.TaskTodo;
import cn.weiyisoft.platform.domain.wf.service.TaskDoneService;
import cn.weiyisoft.platform.domain.wf.service.TaskTodoService;
import cn.weiyisoft.platform.domain.wms.dao.PurchaseOrderMapper;
import cn.weiyisoft.platform.domain.wms.dto.purchaseOrder.PurchaseOrderStatusConst;
import cn.weiyisoft.platform.domain.wms.entity.PurchaseOrder;
import cn.weiyisoft.platform.domain.wms.service.PurchaseOrderService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PurchaseApprovalService {
    private final PurchaseOrderMapper orders;
    private final PurchaseOrderService purchaseOrders;
    private final TaskTodoService todos;
    private final TaskDoneService done;
    private final RoleUserService roleUsers;
    private final RestTemplate workflow;
    private final String gatewayUrl;
    private final String gatewayToken;

    public PurchaseApprovalService(PurchaseOrderMapper orders, PurchaseOrderService purchaseOrders,
                                   TaskTodoService todos, TaskDoneService done, RoleUserService roleUsers,
                                   RestTemplateBuilder builder,
                                   @Value("${purchase.approval.gateway-url:http://127.0.0.1:8088}") String gatewayUrl,
                                   @Value("${purchase.approval.gateway-token:}") String gatewayToken) {
        this.orders = orders;
        this.purchaseOrders = purchaseOrders;
        this.todos = todos;
        this.done = done;
        this.roleUsers = roleUsers;
        this.workflow = builder.setConnectTimeout(Duration.ofSeconds(3)).setReadTimeout(Duration.ofSeconds(10)).build();
        this.gatewayUrl = gatewayUrl.endsWith("/") ? gatewayUrl.substring(0, gatewayUrl.length() - 1) : gatewayUrl;
        this.gatewayToken = gatewayToken;
    }

    @Transactional
    public String start(Long orderId, Long tenantId, Long userId, boolean canAudit) {
        PurchaseOrder order = lockOrder(orderId, tenantId);
        List<TaskTodoDto> pending = pendingFor(order);
        if (!pending.isEmpty() && Objects.equals(order.getStatus(), PurchaseOrderStatusConst.WAIT_MANAGER_AUDIT.getStatus())) {
            return pending.get(0).getProcessInstanceId();
        }
        if (!Objects.equals(order.getStatus(), PurchaseOrderStatusConst.DRAFT.getStatus())) {
            throw new BusException("只有采购草稿可以提交主管审批");
        }
        Set<Long> reviewers = new LinkedHashSet<>(roleUsers.findUsersByPermission("PURCHASEORDER_AUDIT", tenantId));
        if (canAudit) {
            reviewers.add(userId);
        }
        if (reviewers.isEmpty()) {
            throw new BusException("当前租户尚未配置采购审核人员");
        }

        MultiValueMap<String, String> params = orderParams(order);
        params.add("orderSn", order.getOrderSn());
        JsonNode result = send("start", params).path("data");
        String processId = result.path("processInstanceId").asText();
        String taskId = result.path("taskInstanceId").asText();
        if (processId.isEmpty() || taskId.isEmpty()) {
            throw new BusException("工作流没有返回采购审批待办");
        }
        for (Long reviewer : reviewers) {
            TaskTodo todo = new TaskTodo();
            todo.setUserId(reviewer);
            todo.setTenantId(tenantId);
            todo.setOrderSn(order.getOrderSn());
            todo.setUrl(orderUrl(orderId));
            todo.setProcessInstanceId(processId);
            todo.setProcessInstanceName("采购单审批（" + order.getOrderSn() + "）");
            todo.setTaskInstanceId(taskId);
            todo.setTaskName(result.path("taskName").asText());
            todo.setArriveTime(MyDateUtil.currentTimestamp());
            todo.setIsReceived(0);
            todos.save(todo);
        }
        order.setStatus(PurchaseOrderStatusConst.WAIT_MANAGER_AUDIT.getStatus());
        purchaseOrders.update(order);
        return processId;
    }

    @Transactional
    public void approve(Long orderId, Long tenantId, Long userId, String taskId, String comment) {
        PurchaseOrder order = lockOrder(orderId, tenantId);
        if (Objects.equals(order.getStatus(), PurchaseOrderStatusConst.WAIT_CHECK.getStatus()) &&
                !done.list(TaskDoneQueryDto.builder().tenantId(tenantId).userId(userId).orderSn(order.getOrderSn())
                        .url(orderUrl(orderId)).taskInstanceId(taskId).build()).isEmpty()) {
            return;
        }
        if (!Objects.equals(order.getStatus(), PurchaseOrderStatusConst.WAIT_MANAGER_AUDIT.getStatus())) {
            throw new BusException("当前采购单不在待审核状态");
        }
        List<TaskTodoDto> group = pendingFor(order).stream()
                .filter(item -> taskId.equals(item.getTaskInstanceId())).collect(Collectors.toList());
        TaskTodoDto pending = group.stream().filter(item -> userId.equals(item.getUserId())).findFirst()
                .orElseThrow(() -> new BusException("当前采购单没有分配给您的主管审批待办"));

        MultiValueMap<String, String> params = orderParams(order);
        params.add("processInstanceId", pending.getProcessInstanceId());
        params.add("taskInstanceId", pending.getTaskInstanceId());
        params.add("approvalComment", comment);
        send("complete", params);

        todos.todoConvertToDone(comment, 1, pending.convertTo());
        todos.deleteByIds(group.stream().map(TaskTodoDto::getId).collect(Collectors.toList()));
        order.setStatus(PurchaseOrderStatusConst.WAIT_CHECK.getStatus());
        purchaseOrders.update(order);
    }

    private PurchaseOrder lockOrder(Long orderId, Long tenantId) {
        PurchaseOrder order = orders.lockByIdAndTenant(orderId, tenantId);
        if (order == null) {
            throw new BusException("当前租户中找不到这张采购单");
        }
        return order;
    }

    private List<TaskTodoDto> pendingFor(PurchaseOrder order) {
        return todos.list(TaskTodoQueryDto.builder().tenantId(order.getTenantId()).orderSn(order.getOrderSn())
                .url(orderUrl(order.getId())).build());
    }

    private String orderUrl(Long orderId) {
        return "/purchaseOrderSelf/purchaseOrderInfo?id=" + orderId + "&purchaseApproval=true";
    }

    private MultiValueMap<String, String> orderParams(PurchaseOrder order) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("tenantId", order.getTenantId().toString());
        params.add("purchaseOrderId", order.getId().toString());
        return params;
    }

    private JsonNode send(String action, MultiValueMap<String, String> params) {
        if (gatewayToken.isEmpty()) {
            throw new BusException("尚未配置采购审批服务");
        }
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        headers.set("X-Purchase-Approval-Token", gatewayToken);
        JsonNode response;
        try {
            response = workflow.postForObject(gatewayUrl + "/api/erp/purchase-approvals/" + action,
                    new HttpEntity<>(params, headers), JsonNode.class);
        } catch (RestClientException exception) {
            throw new BusException("本机工作流服务未确认采购审批，请稍后重试", exception);
        }
        if (response == null || response.path("code").asInt() != 200) {
            throw new BusException("工作流没有确认采购审批操作");
        }
        return response;
    }
}
