package org.agentelf.action;

import lombok.RequiredArgsConstructor;
import org.agentelf.api.Action;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.function.MethodWithPrompt;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.mustache.ApplyTemplate;
import org.agentelf.task.RunVariables;
import org.agentelf.task.task.Task;
import org.agentelf.type.TypeRepo;
import org.agentelf.yaml.TaskAndActionFactory;
import org.agentelf.yaml.TaskDescription;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CallCreateClassForSourceModel {

    private final ApplyTemplate applyTemplate;
    private final TaskAndActionFactory taskAndActionFactory;
    private final SaveClass saveClass;

    @Action(arguments = {"toSourceModel", "taskMap", "typeRepo"})
    public void callCreateClassForSourceModel(ToSourceModel toSourceModel,
                                            Map<String, TaskDescription> taskMap,
                                            TypeRepo typeRepo) throws Exception {
        for (ReferenceTypeHandle handle : toSourceModel.getAllTypeHandles()) {
            TypeToSource type = toSourceModel.getType(handle);
            Map<MethodHandle, MethodWithPrompt> allMethods = type.getAllMethodsToBeImplemented(typeRepo.getReferenceTypeRepo());
            if(! type.isAbstract(new JavaParserWrapper()) && ! allMethods.isEmpty()) {
                type.setUpdatedSource( new JavaParserWrapper().parse(
                type.withAllMethods(allMethods,CallCreateClassForSourceModel::replacePrompt)).getCompilationUnit());
            }
         }

        for (ReferenceTypeHandle handle : toSourceModel.getAllTypeHandles()) {
            TypeToSource type = toSourceModel.getType(handle);
            Map<MethodHandle, MethodWithPrompt> allMethods = type.getAllMethodsToBeImplemented(typeRepo.getReferenceTypeRepo());
            if(! type.isAbstract(new JavaParserWrapper()) && ! allMethods.isEmpty()) {
                RunVariables runVariables = new RunVariables();
                runVariables.setTypeRepo(typeRepo);
                runVariables.setCurrentType(type);
                runVariables.setToSourceModel(toSourceModel);

                Map<String,Object> context = new HashMap<>();
                context.put("fullQualifiedName" , handle.fullQualifiedName());
                String prompt =
                        type.withAllMethods(allMethods,CallCreateClassForSourceModel::noOp) +
                        applyTemplate.apply(context,"promptCreateClass.mustache");
                runVariables.setPrompt(prompt);
                runVariables.setProcessedTypes(new HashSet<>());
                runVariables.getProcessedTypes().add(handle);
                runVariables.setClassName(handle.name());
                runVariables.setPackageName(handle.packageName());
                TaskDescription taskDescription = taskMap.get("createClass");
                Task task = taskDescription.build(taskAndActionFactory);
                task.execute(runVariables);
                type.update(runVariables.getCreatedClass());
                typeRepo.getReferenceTypeRepo().put(handle,runVariables.getCreatedClass());
            } else {
                saveClass.saveClass(type.getSourceAsString(),handle.packageName(), handle.name(),false);
            }
        }
    }

    private static String noOp(String in) {
        return in;
    }

    public static String replacePrompt(String in) {
        return "Do not implement this method";
    }

}