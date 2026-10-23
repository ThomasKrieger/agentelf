package org.agentelf.javaparser;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.TypeDeclaration;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class CompilationUnitWrapper {

    @Getter
    private final CompilationUnit compilationUnit;

    public boolean isAbstract() {
        for(TypeDeclaration type : compilationUnit.getTypes()) {
            if(type.isClassOrInterfaceDeclaration()) {
                return type.asClassOrInterfaceDeclaration().isInterface();
            }
        }
        return false;
    }

    public boolean declaresMethods() {
        return !compilationUnit
                .findAll(MethodDeclaration.class)
                .isEmpty();
    }

}
