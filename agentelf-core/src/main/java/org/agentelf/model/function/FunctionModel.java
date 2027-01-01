package org.agentelf.model.function;

import lombok.Builder;
import org.agentelf.handle.MethodHandle;
import org.agentelf.javatype.JavaType;
import org.agentelf.model.method.MethodWithPrompt;
import org.agentelf.target.source.TargetSourceType;

import java.io.IOException;
import java.util.List;

@Builder
public record FunctionModel(String name,
                            String prompt,
                            String documentation,
                            List<FunctionArgument> arguments,
                            JavaType returnType) {

    public void addMethod(TargetSourceType model ) throws IOException {
        model.getMethodHandleToPrompt().put(new MethodHandle(
                        name,
                        arguments.stream().map(FunctionArgument::type).map(JavaType::toHandle).toList(),
                        returnType.toHandle()),
                new MethodWithPrompt(name, prompt, documentation, arguments, returnType));
    }

}
