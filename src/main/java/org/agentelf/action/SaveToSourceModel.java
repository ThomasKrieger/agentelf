package org.agentelf.action;

import lombok.RequiredArgsConstructor;
import org.agentelf.api.Action;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.MethodWithPrompt;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.yaml.TaskDescription;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SaveToSourceModel {

    private final SaveClass saveClass;

    @Action(arguments = {"toSourceModel", "taskMap", "typeRepo"})
    public void saveToSourceModel(ToSourceModel toSourceModel,
                                  Map<String, TaskDescription> taskMap,
                                  JavaTypeRepo typeRepo) throws Exception {
        for (ReferenceTypeHandle handle : toSourceModel.getAllTypeHandles()) {
            TypeToSource type = toSourceModel.getType(handle);
            Map<MethodHandle, MethodWithPrompt> allMethods = type.getAllMethodsToBeImplemented(typeRepo.getReferenceTypeRepo());
            saveClass.saveClass(type.getSourceAsString(), handle.packageName(), handle.name(), false);
        }
    }

}
