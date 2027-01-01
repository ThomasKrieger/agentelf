package org.agentelf.model.javamodel;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.model.ModelContainer;
import org.agentelf.model.ModelElement;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.sourcebuilder.SourceBuilder;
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

    public void addToBuilder(SourceBuilder sourceBuilder, ResolveJavaType resolveJavaType) {
        addToBuilder(sourceBuilder,resolveJavaType,interfaces);
        addToBuilder(sourceBuilder,resolveJavaType,classes);
        addToBuilder(sourceBuilder,resolveJavaType,records);
        addToBuilder(sourceBuilder,resolveJavaType,sealedInterfaces);
    }

    public void addElementsWithPromptToSourceModel(JavaTypeRepo typeRepo,
                                                   TargetSourceModel targetSourceModel) throws IOException {
        addElementsWithPromptToSourceModel(typeRepo, targetSourceModel,interfaces);
        addElementsWithPromptToSourceModel(typeRepo, targetSourceModel,classes);
        addElementsWithPromptToSourceModel(typeRepo, targetSourceModel,records);
        addElementsWithPromptToSourceModel(typeRepo, targetSourceModel,sealedInterfaces);
    }

    private void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo,
                                List<? extends ModelElement> types) {
        if(types != null) {
            for(ModelElement type : types) {
                type.addFullyQualifiedName(packageName,referenceTypeRepo);
            }
        }
    }

    private void addToBuilder(SourceBuilder sourceBuilder, ResolveJavaType resolveJavaType, List<? extends ModelElement> types) {
        if(types != null) {
            for(ModelElement type : types) {
                type.addToBuilder(packageName,sourceBuilder,resolveJavaType);
            }
        }
    }

    private void addElementsWithPromptToSourceModel(JavaTypeRepo typeRepo,
                                                    TargetSourceModel targetSourceModel,
                                                    List<? extends ModelElement> types) throws IOException {
        if(types != null) {
            for(ModelElement type : types) {
                type.addElementsWithPromptToSourceModel(packageName,typeRepo, targetSourceModel);
            }
        }
    }

}
