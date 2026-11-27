package org.agentelf.model;

import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.type.ReferenceTypeRepo;
import org.agentelf.type.TypeRepo;

import java.io.IOException;

public interface AgentelfModel {

    void addToBuilder(SourceBuilder sourceBuilder,
                      ModelTypeToJavapoetType modelTypeToJavapoetType);

    void addPromptAndFunctionsOrMethodsToSourceModel(TypeRepo typeRepo, ToSourceModel model, JavaParserWrapper javaParserWrapper) throws IOException;

    void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo);

}
