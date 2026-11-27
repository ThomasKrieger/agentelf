package org.agentelf.model.type;

import com.palantir.javapoet.TypeSpec;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.type.TypeRepo;

import java.io.IOException;
import java.util.List;

public record Interface(String name,
                        String prompt,
                        List<TypeMethod> methods) implements ModelType  {

    public void addToBuilder(String packageName,
                             SourceBuilder sourceBuilder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType) {
        TypeSpec.Builder typeBuilder = sourceBuilder.newInterface(packageName, name);
        if(prompt != null) {
            typeBuilder.addJavadoc(prompt);
        }
    }

    public void addPromptAndMethodsToSourceModel(String packageName, TypeRepo typeRepo, ToSourceModel model, JavaParserWrapper javaParserWrapper) throws IOException {
        if (methods != null) {
            for (TypeMethod method : methods) {
                method.addToSourceModelType(packageName, name, typeRepo, model,javaParserWrapper);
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
