package org.agentelf.model.javamodel;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.InterfaceBuilder;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.target.source.TargetSourceModel;

import java.util.List;

public record SealedInterfaceModel(String name,
                                   List<String> either,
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
        if(either != null) {
            ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,name);
            for(String implementingType : either) {
                JavaTypeBuilder implementingTypeBuilder =  targetSourceModel.getType(new ReferenceTypeHandle(packageName,implementingType)).getTypeSpecBuilder();
                implementingTypeBuilder.addSuperinterface(handle);
            }

        }
    }

}
