package org.agentelf.sourcebuilder;

import org.agentelf.model.function.FunctionArgument;
import org.agentelf.type.Type;

import java.util.List;

public interface ConcreteJavaTypeBuilder {

    void addField(Type type, String name);
    MethodBuilder addMethod(String name, List<FunctionArgument> boundArguments, Type returnType);

}
