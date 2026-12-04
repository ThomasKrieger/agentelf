package org.agentelf.model.functional;

import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.Set;

public interface AlgebraicDataType {

    void addToBuilder(String packageName,
                      SourceBuilder sourceBuilder,
                      ModelTypeToJavapoetType modelTypeToJavapoetType,
                      Set<NotYetBuiltToInterface> notYetBuilt);

}
