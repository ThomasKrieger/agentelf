package org.agentelf.model.javamodel;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.model.ModelContainer;
import org.agentelf.model.ModelElement;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.target.source.TargetSourceModel;

import java.io.IOException;
import java.util.List;

public record JavaModel(String type,
                        @JsonProperty("package") String packageName,
                        String target,
                        List<InterfaceModel> interfaces,
                        List<ClassModel> classes,
                        List<RecordModel> records,
                        @JsonProperty("sealed-interfaces") List<SealedInterfaceModel> sealedInterfaces) implements ModelContainer {

    public void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo) {
        addTypesToRepo(referenceTypeRepo,interfaces);
        addTypesToRepo(referenceTypeRepo,classes);
        addTypesToRepo(referenceTypeRepo,records);
        addTypesToRepo(referenceTypeRepo,sealedInterfaces);
    }

    @Override
    public void addToTargetSourceModel(TargetSourceModel targetSourceModel,
                                       ResolveJavaType resolveJavaType) throws IOException {
        addToTargetSourceModel(targetSourceModel,resolveJavaType,interfaces);
        addToTargetSourceModel(targetSourceModel,resolveJavaType,classes);
        addToTargetSourceModel(targetSourceModel,resolveJavaType,records);
        addToTargetSourceModel(targetSourceModel,resolveJavaType,sealedInterfaces);
    }

    private void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo,
                                List<? extends ModelElement> types) {
        if(types != null) {
            for(ModelElement type : types) {
                type.addFullyQualifiedName(packageName,referenceTypeRepo);
            }
        }
    }

    private void addToTargetSourceModel(TargetSourceModel targetSourceModel,
                                        ResolveJavaType resolveJavaType,
                                        List<? extends ModelElement> types) throws IOException {
        if(types != null) {
            for(ModelElement type : types) {
                type.addToTargetSourceModel(packageName,targetSourceModel,resolveJavaType);
            }
        }
    }

}
