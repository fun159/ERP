package de.jonashackt.springbootvuejs.domain.wrappers;

import org.flowable.engine.runtime.ProcessInstance;

import java.util.Date;

public class WorkflowProcessInstance {
    private ProcessInstance processInstance;

    public WorkflowProcessInstance(ProcessInstance processInstance) {
        this.processInstance = processInstance;
    }

    public String getId() {
        return processInstance.getId();
    }

    public String getProcessDefinitionKey() {
        return processInstance.getProcessDefinitionKey();
    }

    public String getProcessDefinitionName() {
        return processInstance.getProcessDefinitionName();
    }

    public Date getStartTime() {
        return processInstance.getStartTime();
    }
}
