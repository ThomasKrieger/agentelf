package org.agentelf.model.functional;

import org.agentelf.model.FieldDeclaration;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.sourcebuilder.RecordBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.List;
import java.util.Set;

public record Immutable(String name, List<FieldDeclaration> fields) implements AlgebraicDataType {

    @Override
    public void addToBuilder(String packageName,
                             SourceBuilder sourceBuilder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType,
                             Set<NotYetBuiltToInterface> notYetBuilt) {
        RecordBuilder typeBuilder = sourceBuilder.newRecord(packageName, name);
        for(FieldDeclaration field : fields) {
            field.addToBuilder(packageName,typeBuilder, modelTypeToJavapoetType);
        }
    }

}