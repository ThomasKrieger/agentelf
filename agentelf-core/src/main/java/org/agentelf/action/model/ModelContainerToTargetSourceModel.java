package org.agentelf.action.model;

import lombok.extern.slf4j.Slf4j;
import org.agentelf.api.Action;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.ModelContainer;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodWithPrompt;
import org.agentelf.target.source.TargetSourceModel;
import org.agentelf.target.source.TargetSourceType;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

@Component
@Slf4j
public class ModelContainerToTargetSourceModel {

    @Action(arguments = {"model", "typeRepo"}, returnVariable = "targetSourceModel")
    public TargetSourceModel modelContainerToTargetSourceModel(ModelContainer model, JavaTypeRepo typeRepo) throws IOException {
        log.info("model: [{}]", model);
        ResolveJavaType resolveJavaType = new ResolveJavaType(typeRepo);
        TargetSourceModel targetSourceModel = new TargetSourceModel(model.target());

        // First we need to add all newly created types to the JavaTypeRepo
        // so that they are available when resolving imports
        model.addTypesToRepo(typeRepo.getReferenceTypeRepo());

        // Next we can add them to TargetSourceModel
        model.addToTargetSourceModel(targetSourceModel, resolveJavaType);

        // build the source with all methods
        // but without implementation prompt
        for (ReferenceTypeHandle handle : targetSourceModel.getAllTypeHandles()) {
            TargetSourceType type = targetSourceModel.getType(handle);
            Map<MethodHandle, MethodWithPrompt> allMethods = type.getAllMethodsToBeImplemented(typeRepo.getReferenceTypeRepo());
            if (! type.isAbstract(new JavaParserWrapper()) && !allMethods.isEmpty()) {
                type.setUpdatedSource(new JavaParserWrapper().parse(
                        type.withAllMethods(allMethods, ModelContainerToTargetSourceModel::replacePrompt)).getCompilationUnit());
            } else {
                type.setUpdatedSource(new JavaParserWrapper().parse(
                        type.withDeclaredMethods()).getCompilationUnit());
            }

        }
        return targetSourceModel;
    }

    private static String replacePrompt(String in) {
        return "Do not implement this method";
    }

}