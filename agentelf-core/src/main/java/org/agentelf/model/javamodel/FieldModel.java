package org.agentelf.model.javamodel;

import org.agentelf.model.ResolveJavaType;
import org.agentelf.sourcebuilder.ConcreteJavaTypeBuilder;
import org.agentelf.javatype.JavaType;

public record FieldModel(String type, String name) {

    public void addToBuilder(String packageName,
                             ConcreteJavaTypeBuilder typeBuilder,
                             ResolveJavaType resolveJavaType) {
        JavaType type = resolveJavaType.resolve(packageName, this.type);
        if(name != null) {
            typeBuilder.addField(type,name);
        } else {
            typeBuilder.addField(type, this.type);
        }
    }
}
