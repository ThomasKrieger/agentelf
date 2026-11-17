package org.agentelf.sourcebuilder;

import org.agentelf.handle.ReferenceTypeHandle;

import java.util.Set;

public record SourceAndReferencedTypeHandles(String source, Set<ReferenceTypeHandle> referencedTypes) {
}
