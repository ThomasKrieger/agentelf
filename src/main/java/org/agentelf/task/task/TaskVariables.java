package org.agentelf.task.task;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.agentelf.task.TaskOrRunVariables;

@EqualsAndHashCode(callSuper = true)
@Data
public class TaskVariables extends TaskOrRunVariables {

    private String task;

}
