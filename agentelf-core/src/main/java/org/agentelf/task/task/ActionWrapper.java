package org.agentelf.task.task;

import org.agentelf.task.RunVariables;

public interface ActionWrapper {

    void addProperty(String name, String value);
    void execute(RunVariables runVariables);

}
