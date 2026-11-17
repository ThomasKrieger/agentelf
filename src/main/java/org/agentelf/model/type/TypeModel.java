package org.agentelf.model.type;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.type.TypeRepo;

import java.io.IOException;
import java.util.List;

public record TypeModel(@JsonProperty("package") String packageName,
                        List<Interface> interfaces,
                        List<Class> classes) {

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

    public void addMethodsToSourceModel(TypeRepo typeRepo, ToSourceModel model, JavaParserWrapper javaParserWrapper) throws IOException {
        if(classes != null) {
            for(Class aClass : classes) {
                aClass.addMethodsToSourceModel(packageName, typeRepo, model, javaParserWrapper);
            }
        }
        if(interfaces != null) {
            for(Interface anInterface : interfaces) {
                anInterface.addMethodsToSourceModel(packageName, typeRepo, model, javaParserWrapper);
            }
        }
    }

}
