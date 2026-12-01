package org.agentelf.model.typemodel;

import org.agentelf.handle.ReferenceTypeHandle;

public interface ModelType {

    ReferenceTypeHandle getHandle(String packageName);
}
