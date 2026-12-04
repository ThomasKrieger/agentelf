package org.agentelf.model.typemodel;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.FunctionModel;
import org.agentelf.model.function.FunctionDeclarationParser;
import org.agentelf.model.functional.CreateFunction;
import org.agentelf.model.functional.ParserFactory;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.javatype.JavaTypeRepo;

import java.io.IOException;

public record TypeMethod(String declaration,
                         String prompt) {
    public void addToSourceModelType(String packageName,
                                     String name,
                                     JavaTypeRepo typeRepo,
                                     ToSourceModel toSourceModel) throws IOException {
        FunctionDeclarationParser parser = new ParserFactory().create(declaration);
        FunctionModel.FunctionModelBuilder builder = new CreateFunction(typeRepo,packageName).visitFunctionDeclaration(parser.functionDeclaration());
        builder.prompt(prompt);
        FunctionModel function = builder.build();
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,name);
        function.addAsMethod(handle,toSourceModel);
    }

}
