package org.agentelf.target.source;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.agentelf.handle.ReferenceTypeHandle;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@AllArgsConstructor
public class TargetSourceModel {

    private final Map<ReferenceTypeHandle, TargetSourceType> typeToModel =  new HashMap<>();
    @Getter
    private final String target;

    public TargetSourceType getType(ReferenceTypeHandle key) {
        return typeToModel.get(key);
    }

    public Set<ReferenceTypeHandle> getAllTypeHandles() {
        return typeToModel.keySet();
    }

    public void add(TargetSourceType targetSourceType) {
        typeToModel.put(targetSourceType.getHandle(),targetSourceType);
    }

}
