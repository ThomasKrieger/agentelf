package org.agentelf.javatype.referencetypedescription;

import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.ReferenceTypeHandle;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public interface ReferenceTypeDescription {

    ReferenceTypeHandle getHandle();
    void update(ReferenceTypeDescription referenceTypeDescription);
    Optional<RelationDescription> asRelationDescription();
    Optional<SourceDescription> asSourceDescription();

    default Set<ReferenceTypeHandle>  getReferencedClasses() {
        if(asRelationDescription().isEmpty()) {
            return new HashSet<>();
        }
        return asRelationDescription().get().getReferencedClasses();
    }

    default void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented) {
        asRelationDescription().ifPresent(  desc -> desc.addToMethodsToBeImplemented(methodsToBeImplemented));
    }
}
