package org.agentelf.model;

import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.javatype.ReferenceTypeRepo;

import java.io.IOException;

public interface AgentelfModel {

    void addToBuilder(SourceBuilder sourceBuilder,
                      ModelTypeToJavapoetType modelTypeToJavapoetType);

    void addPromptAndFunctionsOrMethodsToSourceModel(JavaTypeRepo typeRepo, ToSourceModel model) throws IOException;

    void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo);

}
