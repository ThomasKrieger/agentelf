package org.agentelf.model.functional;

import org.agentelf.model.ResolveJavaType;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.Set;

public interface AlgebraicDataType {

    void addToBuilder(String packageName,
                      SourceBuilder sourceBuilder,
                      ResolveJavaType resolveJavaType,
                      Set<NotYetBuiltToInterface> notYetBuilt);

}
