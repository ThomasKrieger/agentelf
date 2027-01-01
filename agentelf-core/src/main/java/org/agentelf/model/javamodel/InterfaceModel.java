package org.agentelf.model.javamodel;

import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.InterfaceBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.target.source.TargetSourceModel;

import java.util.List;

public record InterfaceModel(String name,
                             String prompt,
                             List<MethodModel> methods) implements JavaTypeModel<InterfaceBuilder> {


    @Override
    public InterfaceBuilder createJavaTypeBuilder(String packageName) {
        return new SourceBuilder().newInterface(packageName, name);
    }

    @Override
    public void addTypeSpecificValues(String packageName,
                                      TargetSourceModel targetSourceModel,
                                      ResolveJavaType resolveJavaType,
                                      InterfaceBuilder javaTypeBuilder) {

    }


}
