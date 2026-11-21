package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;

public interface ModelType {

    ReferenceTypeHandle getHandle(String packageName);
}
