package de.jonashackt.springbootvuejs.service;

import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.domain.FormBean;
import de.jonashackt.springbootvuejs.domain.FormData;
import de.jonashackt.springbootvuejs.domain.wrappers.WorkflowProcessDefinition;
import de.jonashackt.springbootvuejs.domain.wrappers.WorkflowProcessInstance;
import de.jonashackt.springbootvuejs.domain.wrappers.WorkflowUserTaskInstance;
import de.jonashackt.springbootvuejs.repository.FormDataRepository;
import de.jonashackt.springbootvuejs.repository.FormRepository;
import de.jonashackt.springbootvuejs.utils.CustomPage;
import io.micrometer.core.instrument.util.StringUtils;
import org.apache.commons.io.IOUtils;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.bpmn.model.FlowElement;
import org.flowable.bpmn.model.Process;
import org.flowable.bpmn.model.UserTask;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.impl.ProcessDefinitionQueryProperty;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.repository.ProcessDefinitionQuery;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.engine.runtime.ProcessInstanceQuery;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class WorkflowService {
    @Autowired
    private RepositoryService repositoryService;
    @Autowired
    private RuntimeService runtimeService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private FormRepository formRepository;
    @Autowired
    private FormDataRepository formDataRepository;

    public R<Page> queryWorkflowDefinitions(String definitionKey, String name, Pageable pageable) {
        ProcessDefinitionQuery query = repositoryService.createProcessDefinitionQuery().latestVersion();
        if (StringUtils.isNotBlank(definitionKey)) {
            query.processDefinitionKeyLike(definitionKey);
        }
        if (StringUtils.isNotBlank(name)) {
            query.processDefinitionNameLike(name);
        }
        query.orderBy(new ProcessDefinitionQueryProperty("name_")).asc();
        query.listPage(Integer.parseInt(pageable.getOffset() + ""), pageable.getPageSize());
        return R.success(new CustomPage<>(query.list().stream().map(WorkflowProcessDefinition::new).collect(Collectors.toList()), pageable, query.count()));
    }

    @Transactional
    public void deploy(String content) {
        repositoryService.createDeployment()
                .addInputStream("flow.bpmn", IOUtils.toInputStream(content, StandardCharsets.UTF_8)).deploy();
    }

    @Transactional
    public R<String> start(String key) {
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(key);
        return R.success(processInstance.getId());
    }

    public R<Page> queryWorkflowProcessInstance(Pageable pageable) {
        ProcessInstanceQuery query = runtimeService.createProcessInstanceQuery();
        query.listPage(Integer.parseInt(pageable.getOffset() + ""), pageable.getPageSize());
        return R.success(new CustomPage<>(query.list().stream().map(WorkflowProcessInstance::new).collect(Collectors.toList()), pageable, query.count()));
    }

    public R<Page> queryTask(String group, Pageable pageable) {
        TaskQuery query = taskService.createTaskQuery();
        query.listPage(Integer.parseInt(pageable.getOffset() + ""), pageable.getPageSize());
        query.taskCandidateGroup(StringUtils.isEmpty(group) ? "admin" : group).orderByTaskCreateTime().desc();
        return R.success(new CustomPage<>(query.list().stream().map(t -> {
            ProcessDefinition processDefinition = repositoryService.getProcessDefinition(t.getProcessDefinitionId());
            Optional<FormBean> formBean = getTaskForm(t);
            return new WorkflowUserTaskInstance(t, new WorkflowProcessDefinition(processDefinition), formBean.orElse(null));
        }).collect(Collectors.toList()), pageable, query.count()));
    }

    @Transactional
    public R<String> finishTask(String taskId, FormData formData) {
        Task task = taskService.createTaskQuery().taskId(taskId).singleResult();
        if (task != null && taskService.getVariable(taskId, "purchaseOrderId") != null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "请在 ERP 采购单页面审批");
        }
        boolean hasForm = task != null && !StringUtils.isEmpty(task.getFormKey());
        if (hasForm || formData.getFormId() != null || formData.getFormData() != null) {
            formData.setTaskId(taskId);
            formDataRepository.save(formData);
        }
        taskService.complete(taskId);
        return R.success("success");
    }

    private Optional<FormBean> getTaskForm(Task task) {
        BpmnModel bpmnModel = repositoryService.getBpmnModel(task.getProcessDefinitionId());
        Process process = bpmnModel.getMainProcess();
        for (FlowElement flowElement : process.getFlowElements()) {
            if (flowElement.getId().equals(task.getTaskDefinitionKey()) && flowElement instanceof UserTask) {
                String formKey = ((UserTask) flowElement).getFormKey();
                if (StringUtils.isEmpty(formKey)) return Optional.empty();
                return formRepository.findById(Long.parseLong(formKey));
            }
        }
        return Optional.empty();
    }
}
