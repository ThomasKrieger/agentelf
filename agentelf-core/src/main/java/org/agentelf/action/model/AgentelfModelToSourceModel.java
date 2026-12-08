package org.agentelf.action.model;

import lombok.extern.slf4j.Slf4j;
import org.agentelf.api.Action;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.AgentelfModel;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.function.MethodWithPrompt;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.sourcebuilder.ReferenceTypeHandleAndSource;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class AgentelfModelToSourceModel {

    @Action(arguments = {"model", "typeRepo"}, returnVariable = "toSourceModel")
    public ToSourceModel agentelfModelToSourceModel(AgentelfModel model, JavaTypeRepo typeRepo) throws IOException {
        log.info("model: [{}]", model);
        ResolveJavaType resolveJavaType = new ResolveJavaType(typeRepo);
        Map<ReferenceTypeHandle, TypeToSource> handleToModel = new HashMap<>();

        // First we need to add all newly created types to the JavaTypeRepo
        // so that they are available when resolving imports
        model.addTypesToRepo(typeRepo.getReferenceTypeRepo());

        // them we build the java classes without implementation prompts
        // so we can include them when we have a cycle
        SourceBuilder sourceBuilder = new SourceBuilder();
        model.addToBuilder(sourceBuilder, resolveJavaType);

        for(ReferenceTypeHandleAndSource elem : sourceBuilder.build()) {
            TypeToSource typeToSource = new TypeToSource(elem.handle(), elem.javaTypeBuilder());
            handleToModel.put(elem.handle(),typeToSource);
            typeRepo.getReferenceTypeRepo().put(elem.handle(),typeToSource);
        }

        // here we add all methods
        // they are not added to the source builder
        ToSourceModel toSourceModel =  new ToSourceModel(handleToModel,model.target());
        model.addPromptAndFunctionsOrMethodsToSourceModel(typeRepo,toSourceModel);

        // build the source with all methods
        // but without implementation prompt
        for (ReferenceTypeHandle handle : toSourceModel.getAllTypeHandles()) {
            TypeToSource type = toSourceModel.getType(handle);
            Map<MethodHandle, MethodWithPrompt> allMethods = type.getAllMethodsToBeImplemented(typeRepo.getReferenceTypeRepo());
            if (! type.isAbstract(new JavaParserWrapper()) && !allMethods.isEmpty()) {
                type.setUpdatedSource(new JavaParserWrapper().parse(
                        type.withAllMethods(allMethods, AgentelfModelToSourceModel::replacePrompt)).getCompilationUnit());
            } else {
                type.setUpdatedSource(new JavaParserWrapper().parse(
                        type.withDeclaredMethods()).getCompilationUnit());
            }

        }

        // Now we can rebuild the SourceBuilder for creating the prompts and calling llm in later
        sourceBuilder = new SourceBuilder();
        model.addToBuilder(sourceBuilder, resolveJavaType);

        for(ReferenceTypeHandleAndSource elem : sourceBuilder.build()) {
            handleToModel.get(elem.handle()).resetTypeSpecBuilder(elem.javaTypeBuilder());
        }

        return toSourceModel;
    }

    private static String replacePrompt(String in) {
        return "Do not implement this method";
    }

}