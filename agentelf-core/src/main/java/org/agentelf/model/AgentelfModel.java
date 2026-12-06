package org.agentelf.model;

import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.javatype.ReferenceTypeRepo;

import java.io.IOException;

public interface AgentelfModel {

    String target();

    void addToBuilder(SourceBuilder sourceBuilder,
                      ResolveJavaType resolveJavaType);

    void addPromptAndFunctionsOrMethodsToSourceModel(JavaTypeRepo typeRepo, ToSourceModel model) throws IOException;

    void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo);

}
