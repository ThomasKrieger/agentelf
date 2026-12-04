package org.agentelf.model.function;

import lombok.Builder;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.javatype.JavaType;

import java.io.IOException;
import java.util.List;

@Builder
public record FunctionModel(String name,
                            String prompt,
                            String documentation,
                            List<FunctionArgument> arguments,
                            JavaType returnType) {

    public void addAsFunction(ToSourceModel toSourceModel) throws IOException {
        if(! arguments.isEmpty()) {
            List<FunctionArgument> boundArguments = arguments.subList(1, arguments.size());
            FunctionArgument firstArgument = arguments.getFirst();
            for(ReferenceTypeHandle handle :  toSourceModel.getAllTypeHandles()) {
                TypeToSource model = toSourceModel.getType(handle);
                if(firstArgument.type().toHandle().equals(model.getReferenceTypeHandle())) {
                    model.getMethodHandleToPrompt().put(new MethodHandle(
                            name, boundArguments.stream().map(FunctionArgument::type).map(JavaType::toHandle).toList(),
                            returnType.toHandle()),
                                    new MethodWithPrompt(name,prompt,documentation,boundArguments,returnType));
                }
            }
        }
    }

    public void addAsMethod(ReferenceTypeHandle typeHandle,
                            ToSourceModel toSourceModel) throws IOException {
        TypeToSource model = toSourceModel.getType(typeHandle);
        model.getMethodHandleToPrompt().put(new MethodHandle(
                        name,
                        arguments.stream().map(FunctionArgument::type).map(JavaType::toHandle).toList(),
                        returnType.toHandle()),
                new MethodWithPrompt(name, prompt, documentation, arguments, returnType));
    }

}
