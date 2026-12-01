package org.agentelf.action;

import lombok.RequiredArgsConstructor;
import org.agentelf.api.Action;
import org.agentelf.task.RunVariables;
import org.agentelf.task.task.Task;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.yaml.TaskAndActionFactory;
import org.agentelf.yaml.TaskDescription;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CallCreateClassForProcessPrompt {

    private final TaskAndActionFactory taskAndActionFactory;

    @Action(arguments = {"packageName", "className","prompt", "taskMap", "typeRepo" , "includes" , "test"})
    public void callCreateClassForProcessPrompt(String packageName,
                                                String className,
                                                String prompt,
                                                Map<String, TaskDescription> taskMap,
                                                JavaTypeRepo typeRepo,
                                                List<String> includes,
                                                boolean test) throws Exception {
        RunVariables runVariables = new RunVariables();
        runVariables.setTypeRepo(typeRepo);
        runVariables.setPrompt(prompt);
        runVariables.setIncludes(includes);
        runVariables.setClassName(className);
        runVariables.setPackageName(packageName);
        runVariables.setProcessedTypes(new HashSet<>());
        runVariables.setTest(test);
        TaskDescription taskDescription = taskMap.get("createClass");
        Task task = taskDescription.build(taskAndActionFactory);
        task.execute(runVariables);
    }

}
