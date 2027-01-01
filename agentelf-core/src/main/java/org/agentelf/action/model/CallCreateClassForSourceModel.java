package org.agentelf.action.model;

import lombok.RequiredArgsConstructor;
import org.agentelf.action.ISaveFile;
import org.agentelf.api.Action;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.llm.outputformat.OutputFormatJavaClass;
import org.agentelf.model.method.MethodWithPrompt;
import org.agentelf.target.source.TargetSourceModel;
import org.agentelf.target.source.TargetSourceType;
import org.agentelf.mustache.ApplyTemplate;
import org.agentelf.task.RunVariables;
import org.agentelf.task.task.Task;
import org.agentelf.yaml.TaskAndActionFactory;
import org.agentelf.yaml.TaskDescription;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import static org.agentelf.action.SaveFile.createTargetFilePath;

@Component
@RequiredArgsConstructor
public class CallCreateClassForSourceModel {

    private final ApplyTemplate applyTemplate = new ApplyTemplate();
    private final TaskAndActionFactory taskAndActionFactory;
    private final ISaveFile saveFile;

    @Action(arguments = {"targetSourceModel", "taskMap", "typeRepo"})
    public void callCreateClassForSourceModel(TargetSourceModel targetSourceModel,
                                              Map<String, TaskDescription> taskMap,
                                              JavaTypeRepo typeRepo) throws Exception {

        for (ReferenceTypeHandle handle : targetSourceModel.getAllTypeHandles()) {
            TargetSourceType type = targetSourceModel.getType(handle);
            Map<MethodHandle, MethodWithPrompt> allMethods = type.getAllMethodsToBeImplemented(typeRepo.getReferenceTypeRepo());
            if(! type.isAbstract(new JavaParserWrapper()) && ( (! allMethods.isEmpty()) || type.hasTypePrompt())) {
                RunVariables runVariables = new RunVariables();
                runVariables.setTypeRepo(typeRepo);
                Map<String,Object> context = new HashMap<>();
                context.put("fullQualifiedName" , handle.fullQualifiedName());
                String prompt =
                        type.withAllMethods(allMethods,CallCreateClassForSourceModel::noOp) +
                                type.getTypePrompt()+
                         applyTemplate.apply(context,"promptCreateClass.mustache");
                runVariables.setPrompt(prompt);
                runVariables.setProcessedTypes(new HashSet<>());
                runVariables.getProcessedTypes().add(handle);
                runVariables.setTargetFile(createTargetFilePath(targetSourceModel.getTarget(), handle.packageName(), handle.name()));
                TaskDescription taskDescription = taskMap.get("createClass");
                Task task = taskDescription.build(taskAndActionFactory);
                task.execute(runVariables);
                type.update(runVariables.getCreatedClass());
            } else {
                Path targetFile = createTargetFilePath(targetSourceModel.getTarget(), handle.packageName(), handle.name());
                saveFile.saveFile(type.getSourceAsString(),targetFile, new OutputFormatJavaClass());
            }
        }
    }

    private static String noOp(String in) {
        return in;
    }

}