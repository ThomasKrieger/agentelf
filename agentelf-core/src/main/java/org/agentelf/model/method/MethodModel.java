package org.agentelf.model.method;

import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.function.FunctionDeclarationParser;
import org.agentelf.model.function.FunctionModel;
import org.agentelf.target.source.TargetSourceType;

import java.io.IOException;

public record MethodModel(String declaration,
                          String prompt) {
    public void addToSourceModelType(String packageName,
                                     JavaTypeRepo typeRepo,
                                     TargetSourceType toSourceModel) throws IOException {
        FunctionDeclarationParser parser = new ParserFactory().create(declaration);
        FunctionModel.FunctionModelBuilder builder = new CreateFunction(typeRepo,packageName).visitFunctionDeclaration(parser.functionDeclaration());
        builder.prompt(prompt);
        FunctionModel function = builder.build();
        function.addMethod(toSourceModel);
    }

}
