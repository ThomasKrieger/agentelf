package org.agentelf.model.tosource;

import lombok.AllArgsConstructor;
import org.agentelf.handle.ReferenceTypeHandle;

import java.util.Map;
import java.util.Set;

@AllArgsConstructor
public class ToSourceModel {

    private final Map<ReferenceTypeHandle, TypeToSource> typeToModel;

    public TypeToSource getType(ReferenceTypeHandle key) {
        return typeToModel.get(key);
    }

    public Set<ReferenceTypeHandle> getAllTypeHandles() {
        return typeToModel.keySet();
    }

}
