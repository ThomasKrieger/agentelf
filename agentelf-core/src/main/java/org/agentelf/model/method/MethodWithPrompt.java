package org.agentelf.model.method;

import org.agentelf.model.function.FunctionArgument;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.MethodBuilder;
import org.agentelf.javatype.JavaType;

import java.util.List;

public record MethodWithPrompt(String name,
                               String prompt,
                               String documentation,
                               List<FunctionArgument> arguments,
                               JavaType returnType) {

    public void addToBuilder(JavaTypeBuilder typeSpecBuilder,
                             java.util.function.Function<String,String> processPrompt) {

        typeSpecBuilder.asConcreteJavaTypeBuilder().ifPresent(
                concrete -> {
                    MethodBuilder methodBuilder = concrete.addMethod(name, arguments, returnType);
                    methodBuilder.methodMethodBodyBuilder().addStatement("// " + processPrompt.apply(prompt));
                }
        );
        typeSpecBuilder.asInterfaceBuilder().ifPresent(
                concrete -> {
                     concrete.addAbstractMethod(name, arguments, returnType);
                }
        );
    }

}
