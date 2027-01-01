package org.agentelf.model;

import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.target.source.TargetSourceModel;

import java.io.IOException;

public interface ModelContainer {

    String target();
    void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo);
    void addToTargetSourceModel(TargetSourceModel targetSourceModel, ResolveJavaType resolveJavaType) throws IOException;

}
