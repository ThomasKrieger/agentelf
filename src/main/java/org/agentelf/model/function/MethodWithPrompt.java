package org.agentelf.model.function;

import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeSpec;
import org.agentelf.type.Type;

import java.util.List;

import static org.agentelf.model.function.Function.createBuilder;

public record MethodWithPrompt(String name,
                               String prompt,
                               String documentation,
                               List<FunctionArgument> arguments,
                               Type returnType) {

    public void addToBuilder(TypeSpec.Builder typeSpecBuilder,
                             java.util.function.Function<String,String> processPrompt) {
        MethodSpec.Builder methodBuilder = createBuilder(name,arguments,returnType);
        methodBuilder.addComment(processPrompt.apply(prompt));
        methodBuilder.addStatement("return " + returnType.toHandle().returnValueForPrompt());
        typeSpecBuilder.addMethod(methodBuilder.build());
    }

}
