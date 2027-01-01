package org.agentelf.model.javamodel;

import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.InterfaceBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.List;

public record InterfaceModel(String name,
                             String prompt,
                             List<MethodModel> methods) implements JavaTypeModel<InterfaceBuilder> {


    @Override
    public InterfaceBuilder createJavaTypeBuilder(String packageName, SourceBuilder sourceBuilder) {
        return sourceBuilder.newInterface(packageName, name);
    }

    @Override
    public void addTypeSpecificValues(String packageName,
                                      SourceBuilder sourceBuilder,
                                      ResolveJavaType resolveJavaType,
                                      InterfaceBuilder javaTypeBuilder) {

    }
}
