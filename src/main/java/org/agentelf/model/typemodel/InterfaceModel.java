package org.agentelf.model.typemodel;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.javatype.JavaTypeRepo;

import java.io.IOException;
import java.util.List;

public record InterfaceModel(String name,
                             String prompt,
                             List<TypeMethod> methods) implements ModelType  {

    public void addToBuilder(String packageName,
                             SourceBuilder sourceBuilder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType) {
        sourceBuilder.newInterface(packageName, name);
    }

    public void addPromptAndMethodsToSourceModel(String packageName, JavaTypeRepo typeRepo, ToSourceModel model) throws IOException {
        if (methods != null) {
            for (TypeMethod method : methods) {
                method.addToSourceModelType(packageName, name, typeRepo, model);
            }
        }
        if(prompt != null) {
            ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,name);
            model.getType(handle).setTypePrompt(prompt);
        }
    }


    @Override
    public ReferenceTypeHandle getHandle(String packageName) {
        return new ReferenceTypeHandle(packageName,name);
    }
}
