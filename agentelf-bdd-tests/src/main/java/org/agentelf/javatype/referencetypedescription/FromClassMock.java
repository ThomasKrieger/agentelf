package org.agentelf.javatype.referencetypedescription;

import lombok.Getter;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.MethodWithPrompt;

import java.util.*;

public class FromClassMock implements ReferenceTypeDescription, RelationDescription {

    @Getter
    private final ReferenceTypeHandle handle;
    private final Set<ReferenceTypeHandle> implementedTypes = new HashSet<>();
    private final Map<MethodHandle, MethodWithPrompt> methodsToImplement = new HashMap<>();
    private SourceDescription sourceDescription;

    public FromClassMock(ReferenceTypeHandle handle) {
        this.handle = handle;
    }

    @Override
    public Set<ReferenceTypeHandle> getReferencedClasses() {
        return Collections.emptySet();
    }

    @Override
    public Set<ReferenceTypeHandle> getImplementedTypes() {
        return implementedTypes;
    }

    @Override
    public void update(ReferenceTypeDescription referenceTypeDescription) {
        referenceTypeDescription
                .asSourceDescription()
                .ifPresent(  sourceDescription -> this.sourceDescription = sourceDescription);
    }

    @Override
    public Optional<RelationDescription> asRelationDescription() {
        return Optional.of(this);
    }

    @Override
    public Optional<SourceDescription> asSourceDescription() {
        return Optional.ofNullable(sourceDescription);
    }

    @Override
    public void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented) {
        methodsToImplement.forEach(methodsToBeImplemented::add);
    }


    public void addImplementedType(ReferenceTypeHandle handle) {
        this.implementedTypes.add(handle);
    }

    public void addMethodToImplement(MethodHandle handle, MethodWithPrompt prompt) {
        this.methodsToImplement.put(handle, prompt);
    }

}
