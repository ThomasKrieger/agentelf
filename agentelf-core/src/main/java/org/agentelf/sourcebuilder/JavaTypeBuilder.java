package org.agentelf.sourcebuilder;

import org.agentelf.handle.ReferenceTypeHandle;

import java.util.Optional;
import java.util.Set;

public interface JavaTypeBuilder {

    Optional<InterfaceBuilder> asInterfaceBuilder();
    Optional<ConcreteJavaTypeBuilder> asConcreteJavaTypeBuilder();

    Set<ReferenceTypeHandle> getImplementedTypes();
    void addSuperinterface(ReferenceTypeHandle parent);

    Set<ReferenceTypeHandle> getReferencedTypes();
    String build();

    boolean isAbstract();

    JavaTypeBuilder copy();
}
