package de.jonashackt.springbootvuejs.controller.outside;

import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.domain.FormData;
import de.jonashackt.springbootvuejs.service.WorkflowService;
import de.jonashackt.springbootvuejs.utils.QueryInfo;
import org.flowable.bpmn.model.BpmnModel;
import org.flowable.engine.*;
import org.flowable.engine.runtime.Execution;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.image.ProcessDiagramGenerator;
import org.flowable.task.api.Task;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

@RestController()
@RequestMapping("/api/workflow")
public class WorkflowController {
    @Resource
    private WorkflowService workflowService;
    @Resource
    private RuntimeService runtimeService;
    @Resource
    private TaskService taskService;
    @Resource
    private RepositoryService repositoryService;
    @Resource
    private ProcessEngine processEngine;


    @PostMapping(path = "/models")
    public R<Page> queryModels(@RequestBody QueryInfo queryInfo) {
        return workflowService.queryWorkflowDefinitions(queryInfo.getStringValue("definitionKey"),
                queryInfo.getStringValue("name"), queryInfo.getPageable());
    }

    @PostMapping(path = "/models/deploy")
    public R<String> deploy(@RequestBody QueryInfo queryInfo) {
        workflowService.deploy(queryInfo.getStringValue("content"));
        return R.success("success");
    }

    @GetMapping(path = "/models/start")
    public R<String> start(@RequestParam String key) {
        return workflowService.start(key);
    }

    @PostMapping(path = "/model/instances")
    public R<Page> queryModelInstances(@RequestBody QueryInfo queryInfo) {
        return workflowService.queryWorkflowProcessInstance(queryInfo.getPageable());
    }

    @PostMapping(path = "/tasks")
    public R<Page> queryTasks(@RequestBody QueryInfo queryInfo, HttpServletRequest request) {
        String user = (String) request.getSession().getAttribute("user");
        return workflowService.queryTask(user, queryInfo.getPageable());
    }

    @PostMapping(path = "/tasks/{taskId}/form")
    public R<String> finishTaskWithForm(@PathVariable String taskId, @RequestBody FormData formData) {
        workflowService.finishTask(taskId, formData);
        return R.success("");
    }

    /**
     * 获取流程图
     */
    @GetMapping("/instance/diagram/{processId}")
    public void genProcessDiagram(HttpServletResponse httpServletResponse, @PathVariable String processId) throws Exception {
        ProcessInstance pi = runtimeService.createProcessInstanceQuery().processInstanceId(processId).singleResult();

        //流程走完的不显示图
        if (pi == null) {
            return;
        }
        Task task = taskService.createTaskQuery().processInstanceId(pi.getId()).singleResult();
        //使用流程实例ID，查询正在执行的执行对象表，返回流程实例对象
        String instanceId = task.getProcessInstanceId();
        List<Execution> executions = runtimeService
                .createExecutionQuery()
                .processInstanceId(instanceId)
                .list();

        //得到正在执行的Activity的Id
        List<String> activityIds = new ArrayList<>();
        List<String> flows = new ArrayList<>();
        for (Execution exe : executions) {
            List<String> ids = runtimeService.getActiveActivityIds(exe.getId());
            activityIds.addAll(ids);
        }

        //获取流程图
        BpmnModel bpmnModel = repositoryService.getBpmnModel(pi.getProcessDefinitionId());
        ProcessEngineConfiguration engconf = processEngine.getProcessEngineConfiguration();
        ProcessDiagramGenerator diagramGenerator = engconf.getProcessDiagramGenerator();
        byte[] buf = new byte[1024];
        int length;
        try (InputStream in = diagramGenerator.generateDiagram(bpmnModel, "jpg", activityIds, flows,
                engconf.getActivityFontName(), engconf.getLabelFontName(),
                engconf.getAnnotationFontName(), engconf.getClassLoader(),
                1.0, true);
             OutputStream out = httpServletResponse.getOutputStream()) {
            while ((length = in.read(buf)) != -1) {
                out.write(buf, 0, length);
            }
        }
    }
}
