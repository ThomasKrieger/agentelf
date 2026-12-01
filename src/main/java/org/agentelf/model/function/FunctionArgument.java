package org.agentelf.model.function;

import com.palantir.javapoet.MethodSpec;
import lombok.Builder;
import org.agentelf.javatype.JavaType;

@Builder
public record FunctionArgument(JavaType type, String name) {

    public void addToBuilder(MethodSpec.Builder builder) {
        builder.addParameter(type.toJavapoet(),name);
    }

}
