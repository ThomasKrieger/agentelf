package org.agentelf.model.function;

import com.palantir.javapoet.MethodSpec;
import lombok.Builder;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.type.Type;

import javax.lang.model.element.Modifier;
import java.io.IOException;
import java.util.List;

@Builder
public record Function(String name,
                       String prompt,
                       String documentation,
                       List<FunctionArgument> arguments,
                       Type returnType) {

    public void addAsFunction(ToSourceModel toSourceModel, JavaParserWrapper javaParserWrapper) throws IOException {
        if(! arguments.isEmpty()) {
            List<FunctionArgument> boundArguments = arguments.subList(1, arguments.size());
            FunctionArgument firstArgument = arguments.getFirst();
            for(ReferenceTypeHandle handle :  toSourceModel.getAllTypeHandles()) {
                TypeToSource model = toSourceModel.getType(handle);
                if(firstArgument.type().toHandle().equals(model.getReferenceTypeHandle())) {
                    model.getMethodHandleToPrompt().put(new MethodHandle(
                            name, boundArguments.stream().map(FunctionArgument::type).map(Type::toHandle).toList(),
                            returnType.toHandle()),
                                    new MethodWithPrompt(name,prompt,documentation,boundArguments,returnType));
                    if(model.isAbstract(javaParserWrapper)) {
                        MethodSpec.Builder methodBuilder = createBuilder(name,boundArguments,returnType);
                        methodBuilder.addModifiers(Modifier.ABSTRACT);
                        model.getTypeSpecBuilder().addMethod(methodBuilder.build());
                    }
                }
            }
        }
    }

    public void addAsMethod(ReferenceTypeHandle typeHandle,
                            ToSourceModel toSourceModel,
                            JavaParserWrapper javaParserWrapper) throws IOException {

        TypeToSource model = toSourceModel.getType(typeHandle);
        model.getMethodHandleToPrompt().put(new MethodHandle(
                        name,
                        arguments.stream().map(FunctionArgument::type).map(Type::toHandle).toList(),
                        returnType.toHandle()),
                new MethodWithPrompt(name, prompt, documentation, arguments, returnType));
        if (model.isAbstract(javaParserWrapper)) {
            MethodSpec.Builder methodBuilder = createBuilder(name, arguments, returnType);
            methodBuilder.addModifiers(Modifier.ABSTRACT);
            model.getTypeSpecBuilder().addMethod(methodBuilder.build());
        }
    }

    static MethodSpec.Builder createBuilder(String name,List<FunctionArgument> boundArguments,Type returnType) {
        MethodSpec.Builder methodBuilder = MethodSpec.methodBuilder(name).addModifiers(Modifier.PUBLIC);
        methodBuilder.returns(returnType.toJavapoet());
        boundArguments.forEach(  arg-> arg.addToBuilder(methodBuilder));
        return methodBuilder;
    }

}
