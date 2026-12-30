package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.tosource.ToSourceModel;

import java.io.IOException;


public interface TypeModel  {

    String name();

     void addToBuilder(String packageName,
                       SourceBuilder sourceBuilder,
                       ResolveJavaType resolveJavaType);

    void addElementsWithPromptToSourceModel(String packageName,
                                            JavaTypeRepo typeRepo,
                                            ToSourceModel toSourceModel) throws IOException;

    default void addFullyQualifiedName(String packageName, ReferenceTypeRepo referenceTypeRepo) {
        referenceTypeRepo.addForImportLookupOnly(new ReferenceTypeHandle(packageName,name()));
    }

}
