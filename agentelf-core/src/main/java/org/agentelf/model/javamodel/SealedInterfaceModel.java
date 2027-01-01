package org.agentelf.model.javamodel;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.InterfaceBuilder;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.List;

public record SealedInterfaceModel(String name,
                                   List<String> either,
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
        if(either != null) {
            ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,name);

            for(String implementingType : either) {
                JavaTypeBuilder implementingTypeBuilder = sourceBuilder.get(packageName,implementingType);
                implementingTypeBuilder.addSuperinterface(handle);
            }
            sourceBuilder.newInterface(packageName,name);
        }
    }

}
