package org.agentelf.model;

import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.target.source.TargetSourceModel;

import java.io.IOException;

public interface ModelContainer {

    String target();
    void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo);
    void addToBuilder(SourceBuilder sourceBuilder, ResolveJavaType resolveJavaType);
    void addElementsWithPromptToSourceModel(JavaTypeRepo typeRepo, TargetSourceModel targetSourceModel) throws IOException;

}
