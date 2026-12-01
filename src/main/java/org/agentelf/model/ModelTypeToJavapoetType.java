package org.agentelf.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.function.FunctionDeclarationParser;
import org.agentelf.model.functional.CreateFunction;
import org.agentelf.model.functional.ParserFactory;
import org.agentelf.javatype.JavaType;

@AllArgsConstructor
public class ModelTypeToJavapoetType {

    @Getter
    private final JavaTypeRepo typeRepo;

    /**
     * search the type in the following places:
     * 1) in the usedFromPackageName
     * 2) in imports
     * 3) in java.lang either primitive
     * 4) in other jars which are part of the project
     *
     */
    public JavaType toJavapoetType(String usedFromPackageName, String type) {
        FunctionDeclarationParser parser = new ParserFactory().create(type);
        return new CreateFunction(typeRepo,usedFromPackageName).visitType(parser.type());
    }

}
