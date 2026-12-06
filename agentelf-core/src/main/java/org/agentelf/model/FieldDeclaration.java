package org.agentelf.model;

import org.agentelf.sourcebuilder.ConcreteJavaTypeBuilder;
import org.agentelf.javatype.JavaType;

public record FieldDeclaration(String type, String name) {

    public void addToBuilder(String packageName, ConcreteJavaTypeBuilder typeBuilder, ResolveJavaType resolveJavaType) {
        JavaType type = resolveJavaType.resolve(packageName, this.type);
        if(name != null) {
            typeBuilder.addField(type,name);
        } else {
            typeBuilder.addField(type, this.type);
        }
    }
}
