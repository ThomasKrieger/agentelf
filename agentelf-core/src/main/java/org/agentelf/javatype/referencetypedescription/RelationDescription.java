package org.agentelf.javatype.referencetypedescription;

import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.ReferenceTypeHandle;

import java.util.Set;

public interface RelationDescription {

    ReferenceTypeHandle getHandle();
    Set<ReferenceTypeHandle> getReferencedClasses();
    Set<ReferenceTypeHandle> getImplementedTypes();
    void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented);

}
