package org.agentelf.model.state;

import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.sourcebuilder.SourceBuilder;

public interface AbstractOrConcreteState {

    void addToBuilder(String packageName,
                      SourceBuilder sourceBuilder,
                      ModelTypeToJavapoetType modelTypeToJavapoetType);

}
