package org.agentelf.action;

import lombok.RequiredArgsConstructor;
import org.agentelf.api.Action;
import org.agentelf.task.RunVariables;
import org.agentelf.task.task.Task;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.yaml.TaskAndActionFactory;
import org.agentelf.yaml.TaskDescription;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CallCreateClassForProcessPrompt {

    private final TaskAndActionFactory taskAndActionFactory;

    @Action(arguments = {"target", "prompt" , "taskMap", "typeRepo" , "includes" })
    public void callCreateClassForProcessPrompt(String target,
                                                String prompt,
                                                Map<String, TaskDescription> taskMap,
                                                JavaTypeRepo typeRepo,
                                                List<String> includes) throws Exception {
        RunVariables runVariables = new RunVariables();
        runVariables.setTypeRepo(typeRepo);
        runVariables.setPrompt(prompt);
        runVariables.setIncludes(includes);
        runVariables.setTargetFile(Path.of(target));
        runVariables.setProcessedTypes(new HashSet<>());
        TaskDescription taskDescription = taskMap.get("createClass");
        Task task = taskDescription.build(taskAndActionFactory);
        task.execute(runVariables);
    }

}
