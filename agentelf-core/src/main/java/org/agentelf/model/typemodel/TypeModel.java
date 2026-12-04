package org.agentelf.model.typemodel;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.AgentelfModel;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.javatype.ReferenceTypeRepo;

import java.io.IOException;
import java.util.List;

public record TypeModel(String type,
                        @JsonProperty("package") String packageName,
                        List<InterfaceModel> interfaces,
                        List<ClassModel> classes) implements AgentelfModel {

    public void addToBuilder(SourceBuilder sourceBuilder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType) {
        if(classes != null) {
            for(ClassModel aClassModel : classes) {
                aClassModel.addToBuilder(packageName,sourceBuilder, modelTypeToJavapoetType);
            }
        }
        if(interfaces != null) {
            for(InterfaceModel anInterfaceModel : interfaces) {
                anInterfaceModel.addToBuilder(packageName,sourceBuilder, modelTypeToJavapoetType);
            }
        }
    }

    public void addPromptAndFunctionsOrMethodsToSourceModel(JavaTypeRepo typeRepo, ToSourceModel model) throws IOException {
        if(classes != null) {
            for(ClassModel aClassModel : classes) {
                aClassModel.addPromptAndMethodsToSourceModel(packageName, typeRepo, model);
            }
        }
        if(interfaces != null) {
            for(InterfaceModel anInterfaceModel : interfaces) {
                anInterfaceModel.addPromptAndMethodsToSourceModel(packageName, typeRepo, model);
            }
        }
    }

    @Override
    public void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo) {
        if(classes != null) {
            addInheritanceToRepo(referenceTypeRepo,classes);
        }
        if(interfaces != null) {
            addInheritanceToRepo(referenceTypeRepo,interfaces);
        }
    }

    private void addInheritanceToRepo(ReferenceTypeRepo referenceTypeRepo,
                                      List<? extends ModelType> types) {
        for(ModelType type : types) {
            referenceTypeRepo.addType(type.getHandle(packageName));
        }
    }

}
