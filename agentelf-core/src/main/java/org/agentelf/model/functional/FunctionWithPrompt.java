package org.agentelf.model.functional;

import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.function.FunctionModel;
import org.agentelf.model.function.FunctionDeclarationParser;

public record FunctionWithPrompt(String declaration,
                                 String prompt,
                                 String documentation) {

    public FunctionModel toFunction(String defaultPackage, JavaTypeRepo typeRepo) {
        FunctionDeclarationParser parser = new ParserFactory().create(declaration);
        FunctionModel.FunctionModelBuilder builder = new CreateFunction(typeRepo,defaultPackage).visitFunctionDeclaration(parser.functionDeclaration());
        builder.prompt(prompt);
        builder.documentation(documentation);
        return builder.build();
    }

}
