package org.agentelf.model;

import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.target.source.TargetSourceModel;

import java.io.IOException;


public interface ModelElement {

    void addToTargetSourceModel(String packageName,
                      TargetSourceModel targetSourceModel,
                      ResolveJavaType resolveJavaType) throws IOException;

    void addFullyQualifiedName(String packageName,
                               ReferenceTypeRepo referenceTypeRepo);
}
