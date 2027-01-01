package org.agentelf.model;

import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.target.source.TargetSourceModel;

import java.io.IOException;


public interface ModelElement {
     void addToBuilder(String packageName,
                       SourceBuilder sourceBuilder,
                       ResolveJavaType resolveJavaType);
    void addElementsWithPromptToSourceModel(String packageName,
                                            JavaTypeRepo typeRepo,
                                            TargetSourceModel targetSourceModel) throws IOException;
    void addFullyQualifiedName(String packageName,
                               ReferenceTypeRepo referenceTypeRepo);
}
