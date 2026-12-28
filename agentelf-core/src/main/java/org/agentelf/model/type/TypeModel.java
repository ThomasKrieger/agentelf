package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.tosource.TypeToSource;

import java.io.IOException;

/**
 * creation of the ToSourceModel consists of to steps
 * first add the fully qualified name to the type repo to allow name lookup
 * in the second step the TypeToSource can be created
 * A TypeModel represents exactly one TypeToSource
 */
public interface TypeModel  {

    String name();
    TypeToSource createTypeToSource(String packageName,
                                    SourceBuilder sourceBuilder,
                                    ResolveJavaType resolveJavaType,
                                    JavaTypeRepo typeRepo) throws IOException;

    default void addFullyQualifiedName(String packageName, ReferenceTypeRepo referenceTypeRepo) {
        referenceTypeRepo.addForImportLookupOnly(new ReferenceTypeHandle(packageName,name()));
    }

}
