package org.agentelf.model.typemodel;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.AgentelfModel;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.javatype.ReferenceTypeRepo;

import java.io.IOException;
import java.util.List;

public record TypeModel(String type,
                        @JsonProperty("package") String packageName,
                        String target,
                        List<InterfaceModel> interfaces,
                        List<ClassModel> classes) implements AgentelfModel {

    public void addToBuilder(SourceBuilder sourceBuilder,
                             ResolveJavaType resolveJavaType) {
        if(classes != null) {
            for(ClassModel aClassModel : classes) {
                aClassModel.addToBuilder(packageName,sourceBuilder, resolveJavaType);
            }
        }
        if(interfaces != null) {
            for(InterfaceModel anInterfaceModel : interfaces) {
                anInterfaceModel.addToBuilder(packageName,sourceBuilder, resolveJavaType);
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
            addForImportLookupOnly(referenceTypeRepo,classes);
        }
        if(interfaces != null) {
            addForImportLookupOnly(referenceTypeRepo,interfaces);
        }
    }

    private void addForImportLookupOnly(ReferenceTypeRepo referenceTypeRepo,
                                        List<? extends ModelType> types) {
        for(ModelType type : types) {
            referenceTypeRepo.addForImportLookupOnly(type.getHandle(packageName));
        }
    }

}
