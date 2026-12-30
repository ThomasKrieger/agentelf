package org.agentelf.model.source;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.type.ClassModel;
import org.agentelf.model.type.InterfaceModel;
import org.agentelf.model.type.TypeModel;
import org.agentelf.model.type.SealedInterfaceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.tosource.ToSourceModel;

import java.io.IOException;
import java.util.List;

public record SourceModel(@JsonProperty("package") String packageName,
                          String target,
                          List<InterfaceModel> interfaces,
                          List<ClassModel> classes,
                          @JsonProperty("sealed-interfaces") List<SealedInterfaceModel> sealedInterfaces) {

    public void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo) {
        addTypesToRepo(referenceTypeRepo,interfaces);
        addTypesToRepo(referenceTypeRepo,classes);
        addTypesToRepo(referenceTypeRepo, sealedInterfaces);
    }

    public void addToBuilder(SourceBuilder sourceBuilder, ResolveJavaType resolveJavaType) {
        addToBuilder(sourceBuilder,resolveJavaType,interfaces);
        addToBuilder(sourceBuilder,resolveJavaType,classes);
        addToBuilder(sourceBuilder,resolveJavaType, sealedInterfaces);
    }

    public void addElementsWithPromptToSourceModel(JavaTypeRepo typeRepo,
                                                   ToSourceModel toSourceModel) throws IOException {
        addElementsWithPromptToSourceModel(typeRepo,toSourceModel,interfaces);
        addElementsWithPromptToSourceModel(typeRepo,toSourceModel,classes);
        addElementsWithPromptToSourceModel(typeRepo,toSourceModel, sealedInterfaces);
    }

    private void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo,
                                List<? extends TypeModel> types) {
        if(types != null) {
            for(TypeModel type : types) {
                type.addFullyQualifiedName(packageName,referenceTypeRepo);
            }
        }
    }

    private void addToBuilder(SourceBuilder sourceBuilder, ResolveJavaType resolveJavaType, List<? extends TypeModel> types) {
        if(types != null) {
            for(TypeModel type : types) {
                type.addToBuilder(packageName,sourceBuilder,resolveJavaType);
            }
        }
    }

    private void addElementsWithPromptToSourceModel(JavaTypeRepo typeRepo,
                                                    ToSourceModel toSourceModel,
                                                    List<? extends TypeModel> types) throws IOException {
        if(types != null) {
            for(TypeModel type : types) {
                type.addElementsWithPromptToSourceModel(packageName,typeRepo,toSourceModel);
            }
        }
    }

}
