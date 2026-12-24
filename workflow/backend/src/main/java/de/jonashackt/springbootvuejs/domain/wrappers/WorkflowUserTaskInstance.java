package de.jonashackt.springbootvuejs.domain.wrappers;


import de.jonashackt.springbootvuejs.domain.FormBean;
import org.flowable.task.api.Task;

public class WorkflowUserTaskInstance {
    private Task userTask;
    private WorkflowProcessDefinition processDefinition;
    private FormBean formBean;

    public WorkflowUserTaskInstance(Task userTask, WorkflowProcessDefinition processDefinition, FormBean formBean) {
        this.userTask = userTask;
        this.processDefinition = processDefinition;
        this.formBean = formBean;
    }

    public String getId() {
        return userTask.getId();
    }

    public String getName() {
        return userTask.getName();
    }

    public String getProcessInstanceId() {
        return userTask.getProcessInstanceId();
    }

    public WorkflowProcessDefinition getProcessDefinition() {
        return processDefinition;
    }

    public FormBean getFormBean() {
        return formBean;
    }
}
