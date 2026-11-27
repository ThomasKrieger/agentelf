package org.agentelf.model.type;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.AgentelfModel;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.type.ReferenceTypeRepo;
import org.agentelf.type.TypeRepo;

import java.io.IOException;
import java.util.List;

public record TypeModel(String type,
                        @JsonProperty("package") String packageName,
                        List<Interface> interfaces,
                        List<Class> classes) implements AgentelfModel {

    public void addToBuilder(SourceBuilder sourceBuilder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType) {
        if(classes != null) {
            for(Class aClass : classes) {
                aClass.addToBuilder(packageName,sourceBuilder, modelTypeToJavapoetType);
            }
        }
        if(interfaces != null) {
            for(Interface anInterface : interfaces) {
                anInterface.addToBuilder(packageName,sourceBuilder, modelTypeToJavapoetType);
            }
        }
    }

    public void addPromptAndFunctionsOrMethodsToSourceModel(TypeRepo typeRepo, ToSourceModel model, JavaParserWrapper javaParserWrapper) throws IOException {
        if(classes != null) {
            for(Class aClass : classes) {
                aClass.addPromptAndMethodsToSourceModel(packageName, typeRepo, model, javaParserWrapper);
            }
        }
        if(interfaces != null) {
            for(Interface anInterface : interfaces) {
                anInterface.addPromptAndMethodsToSourceModel(packageName, typeRepo, model, javaParserWrapper);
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
