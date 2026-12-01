package org.agentelf.model;

import org.agentelf.sourcebuilder.ConcreteJavaTypeBuilder;
import org.agentelf.type.Type;

public record FieldDeclaration(String type, String name) {

    public void addToBuilder(String packageName, ConcreteJavaTypeBuilder typeBuilder, ModelTypeToJavapoetType modelTypeToJavapoetType) {
        Type type = modelTypeToJavapoetType.toJavapoetType(packageName, this.type);
        if(name != null) {
            typeBuilder.addField(type,name);
        } else {
            typeBuilder.addField(type, this.type);
        }
    }
}
