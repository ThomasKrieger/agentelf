package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.function.Function;
import org.agentelf.model.function.FunctionDeclarationParser;
import org.agentelf.model.functional.CreateFunction;
import org.agentelf.model.functional.ParserFactory;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.type.TypeRepo;

import java.io.IOException;

public record TypeMethod(String declaration,
                         String prompt) {
    public void addToSourceModelType(String packageName,
                                     String name,
                                     TypeRepo typeRepo,
                                     ToSourceModel toSourceModel,
                                     JavaParserWrapper javaParserWrapper) throws IOException {
        FunctionDeclarationParser parser = new ParserFactory().create(declaration);
        Function.FunctionBuilder builder = new CreateFunction(typeRepo,packageName).visitFunctionDeclaration(parser.functionDeclaration());
        builder.prompt(prompt);
        Function function = builder.build();
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,name);
        function.addAsMethod(handle,toSourceModel,javaParserWrapper);
    }

}
