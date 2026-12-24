package de.jonashackt.springbootvuejs.domain.wrappers;

import org.flowable.engine.repository.ProcessDefinition;

public class WorkflowProcessDefinition {

    private ProcessDefinition processDefinition;

    public WorkflowProcessDefinition(ProcessDefinition processDefinition) {
        this.processDefinition = processDefinition;
    }

    public String getName() {
        return processDefinition.getName();
    }

    public int getVersion() {
        return processDefinition.getVersion();
    }

    public String getKey() {
        return processDefinition.getKey();
    }
}
