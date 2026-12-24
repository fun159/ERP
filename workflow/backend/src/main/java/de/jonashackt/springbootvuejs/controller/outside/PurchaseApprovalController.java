package de.jonashackt.springbootvuejs.controller.outside;

import de.jonashackt.springbootvuejs.common.R;
import org.flowable.engine.HistoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/erp/purchase-approvals")
public class PurchaseApprovalController {
    private static final String PROCESS_KEY = "hw5_purchase_approval";

    private final RuntimeService runtimeService;
    private final TaskService taskService;
    private final HistoryService historyService;
    private final String gatewayToken;

    public PurchaseApprovalController(RuntimeService runtimeService, TaskService taskService,
                                      HistoryService historyService,
                                      @Value("${purchase.approval.gateway-token:}") String gatewayToken) {
        this.runtimeService = runtimeService;
        this.taskService = taskService;
        this.historyService = historyService;
        this.gatewayToken = gatewayToken;
    }

    @PostMapping("/start")
    @Transactional
    public R<Map<String, String>> start(@RequestHeader("X-Purchase-Approval-Token") String token,
                                        @RequestParam Long tenantId, @RequestParam Long purchaseOrderId,
                                        @RequestParam String orderSn) {
        authorize(token);
        String businessKey = businessKey(tenantId, purchaseOrderId);
        ProcessInstance instance = runtimeService.createProcessInstanceQuery()
                .processDefinitionKey(PROCESS_KEY).processInstanceBusinessKey(businessKey).singleResult();
        if (instance == null) {
            Map<String, Object> variables = new HashMap<>();
            variables.put("purchaseOrderId", purchaseOrderId);
            variables.put("tenantId", tenantId);
            variables.put("orderSn", orderSn);
            instance = runtimeService.startProcessInstanceByKey(PROCESS_KEY, businessKey, variables);
        }
        Task task = taskService.createTaskQuery().processInstanceId(instance.getId()).singleResult();
        if (task == null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "采购审批待办未生成");
        }
        Map<String, String> data = new HashMap<>();
        data.put("processInstanceId", instance.getId());
        data.put("taskInstanceId", task.getId());
        data.put("taskName", task.getName());
        return R.success(data);
    }

    @PostMapping("/complete")
    @Transactional
    public R<String> complete(@RequestHeader("X-Purchase-Approval-Token") String token,
                              @RequestParam Long tenantId, @RequestParam Long purchaseOrderId,
                              @RequestParam String processInstanceId, @RequestParam String taskInstanceId,
                              @RequestParam String approvalComment) {
        authorize(token);
        String businessKey = businessKey(tenantId, purchaseOrderId);
        Task task = taskService.createTaskQuery().taskId(taskInstanceId)
                .processInstanceId(processInstanceId).processDefinitionKey(PROCESS_KEY)
                .processInstanceBusinessKey(businessKey).singleResult();
        if (task != null) {
            taskService.addComment(task.getId(), processInstanceId, approvalComment);
            taskService.complete(task.getId());
        }
        HistoricProcessInstance archived = historyService.createHistoricProcessInstanceQuery()
                .processInstanceId(processInstanceId).processDefinitionKey(PROCESS_KEY)
                .processInstanceBusinessKey(businessKey).finished().singleResult();
        if (archived == null || !"EndEvent_0yfpm86".equals(archived.getEndActivityId()) ||
                historyService.createHistoricTaskInstanceQuery().taskId(taskInstanceId)
                        .processInstanceId(processInstanceId).finished().count() != 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "采购审批未到达归档节点");
        }
        return R.success("success");
    }

    private void authorize(String token) {
        if (gatewayToken.isEmpty() || !MessageDigest.isEqual(gatewayToken.getBytes(StandardCharsets.UTF_8),
                token.getBytes(StandardCharsets.UTF_8))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    private String businessKey(Long tenantId, Long purchaseOrderId) {
        return "purchase:" + tenantId + ":" + purchaseOrderId;
    }
}
