package org.agentelf.cli;

import lombok.AllArgsConstructor;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.task.RunVariables;
import org.agentelf.task.task.Task;
import org.agentelf.task.task.TaskVariables;
import org.agentelf.task.task.TaskVariablesMapper;
import org.agentelf.yaml.GenericYAMLParser;
import org.agentelf.yaml.TaskAndActionFactorySpring;
import org.agentelf.yaml.TaskDescription;

import java.io.IOException;
import java.io.Reader;
import java.util.Map;

/**
 * Main entry point for end to end tests fields normal use
 */
@AllArgsConstructor
public class RunTask {

    private final Map<String, TaskDescription> taskMap;
    private final TaskAndActionFactorySpring taskAndActionFactorySpring;

    public void run(Reader configYml) throws IOException {
        TaskVariables taskVariables = new GenericYAMLParser<>(TaskVariables.class)
                .parse(configYml);
        run(taskVariables);
    }

    public void run(TaskVariables taskVariables) throws IOException {
        String taskName = taskVariables.getTask();
        TaskDescription taskDescription = taskMap.get(taskName);
        if (taskDescription == null) {
            System.err.println("Task not found: " + taskName);
            System.err.println("Available tasks:");
            taskMap.keySet().stream()
                    .sorted()
                    .forEach(key -> System.err.println("  " + key));
            throw new IllegalArgumentException(
                    "Task '" + taskName + "' not found. Available tasks: "
                            + String.join(", ", taskMap.keySet()));
        }
        RunVariables runVariables = TaskVariablesMapper.INSTANCE.toRunVariables(taskVariables);
        runVariables.setTaskMap(taskMap);
        runVariables.setTypeRepo(new JavaTypeRepo());

        Task task = taskDescription.build(taskAndActionFactorySpring);
        task.execute(runVariables);
    }

}
