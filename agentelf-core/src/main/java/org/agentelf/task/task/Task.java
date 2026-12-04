package org.agentelf.task.task;

import lombok.Getter;
import org.agentelf.task.RunVariables;

import java.util.LinkedList;
import java.util.List;

@Getter
public class Task {

    private final List<ActionWrapper> actions = new LinkedList<>();

    public void addAction(ActionWrapper actionWrapper) {
        actions.add(actionWrapper);
    }

    public void execute(RunVariables runVariables) {
        for(ActionWrapper actionWrapper : actions) {
            actionWrapper.execute(runVariables);
        }
    }

}
