package org.agentelf.action;

import lombok.extern.slf4j.Slf4j;
import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.functional.FunctionalModel;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.sourcebuilder.ReferenceTypeHandleAndSource;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.type.TypeRepo;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class FunctionalModelToSourceModel {

    @Action(arguments = {"model", "typeRepo"}, returnVariable = "toSourceModel")
    public ToSourceModel functionalModelToSourceModel(FunctionalModel model, TypeRepo typeRepo) throws IOException {
        log.info("model: [{}]", model);

        model.addTypesToRepo(typeRepo.getReferenceTypeRepo());

        ModelTypeToJavapoetType modelTypeToJavapoetType = new ModelTypeToJavapoetType(typeRepo);
        SourceBuilder sourceBuilder = new SourceBuilder();
        model.addToBuilder(sourceBuilder, modelTypeToJavapoetType);

        Map<ReferenceTypeHandle, TypeToSource> handleToModel = new HashMap<>();
        for(ReferenceTypeHandleAndSource elem : sourceBuilder.build()) {
            TypeToSource typeToSource = new TypeToSource(elem.handle(), elem.source());
            handleToModel.put(elem.handle(),typeToSource);
            typeRepo.getReferenceTypeRepo().put(elem.handle(),typeToSource);
        }
        ToSourceModel toSourceModel =  new ToSourceModel(handleToModel);
        model.addPromptAndFunctionsOrMethodsToSourceModel(typeRepo,toSourceModel, new JavaParserWrapper());
        return toSourceModel;
    }

}