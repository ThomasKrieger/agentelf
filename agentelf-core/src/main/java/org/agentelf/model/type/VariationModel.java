package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.referencetypedescription.ReferenceTypeDescription;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.tosource.TypeToSource;

import java.io.IOException;
import java.util.List;

public record VariationModel(String name, List<String> either) implements TypeModel {

    @Override
    public TypeToSource createTypeToSource(String packageName,
                                           SourceBuilder sourceBuilder,
                                           ResolveJavaType resolveJavaType,
                                           JavaTypeRepo typeRepo) throws IOException {
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,name);

        for(String implementingType : either) {
            ReferenceTypeDescription referenceTypeDescription = typeRepo.getReferenceTypeRepo()
                    .getReferenceTypeDescription(new ReferenceTypeHandle(packageName, implementingType));
            referenceTypeDescription.asSourceDescription().get().implemets(handle);
        }
        return new TypeToSource(handle, sourceBuilder.newInterface(packageName,name));
    }


}
