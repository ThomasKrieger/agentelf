package org.agentelf.yaml;

import org.agentelf.llm.LLMModelType;
import org.agentelf.task.task.ActionWrapper;
import org.agentelf.task.task.Task;

public interface TaskAndActionFactory {

    Task createTask(String name);
    ActionWrapper createAction(String name);
    LLMModelType getLLMModelType(String name);

}
