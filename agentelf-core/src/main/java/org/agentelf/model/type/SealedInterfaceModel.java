package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.tosource.ToSourceModel;

import java.io.IOException;
import java.util.List;

public record SealedInterfaceModel(String name, List<String> either) implements TypeModel {

    @Override
    public void addToBuilder(String packageName,
                             SourceBuilder sourceBuilder,
                             ResolveJavaType resolveJavaType) {
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,name);

        for(String implementingType : either) {
            JavaTypeBuilder javaTypeBuilder = sourceBuilder.get(packageName,implementingType);
            javaTypeBuilder.addSuperinterface(handle);
        }
        sourceBuilder.newInterface(packageName,name);
    }

    @Override
    public void addElementsWithPromptToSourceModel(String packageName,
                                                   JavaTypeRepo typeRepo,
                                                   ToSourceModel toSourceModel) throws IOException {

    }


}
