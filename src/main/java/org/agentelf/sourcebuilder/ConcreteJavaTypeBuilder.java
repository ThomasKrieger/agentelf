package org.agentelf.sourcebuilder;

import org.agentelf.model.function.FunctionArgument;
import org.agentelf.javatype.JavaType;

import java.util.List;

public interface ConcreteJavaTypeBuilder {

    void addField(JavaType type, String name);
    MethodBuilder addMethod(String name, List<FunctionArgument> boundArguments, JavaType returnType);

}
