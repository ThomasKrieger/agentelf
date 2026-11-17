package org.agentelf.model;

import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeName;
import com.palantir.javapoet.TypeSpec;

public record FieldDeclaration(String type, String name) {

    public void addToBuilder(String packageName,
                             MethodSpec.Builder builder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType) {
        TypeName typeName = modelTypeToJavapoetType.toJavapoetType(packageName, type);
        if(name != null) {
            builder.addParameter(typeName,name);
        } else {
            builder.addParameter(typeName,type);
        }
    }

    public void addToBuilder(String packageName, TypeSpec.Builder typeBuilder, ModelTypeToJavapoetType modelTypeToJavapoetType) {
        TypeName typeName = modelTypeToJavapoetType.toJavapoetType(packageName, type);
        if(name != null) {
            typeBuilder.addField(typeName,name);
        } else {
            typeBuilder.addField(typeName,type);
        }
    }
}
