
package org.agentelf.type.referencetypedescription;

import com.github.javaparser.ast.CompilationUnit;
import lombok.Getter;
import lombok.Setter;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.prompt.ProcessPrompt;
import sootup.java.core.JavaSootClass;

import java.util.Set;

@Getter
public class FromSource implements ReferenceTypeDescription {

    private final ReferenceTypeHandle handle;

    @Setter
    private JavaSootClass javaSootClass;

    private CompilationUnit compilationUnit;

    public FromSource(ReferenceTypeHandle handle, CompilationUnit compilationUnit) {
        this.handle = handle;
        this.compilationUnit = compilationUnit;
    }

    @Override
    public void update(CompilationUnit parse) {
        compilationUnit = parse;
    }

    @Override
    public void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented, ProcessPrompt processPrompt) {
    }

    @Override
    public String asSourceOrWithPrompt(ProcessPrompt processPrompt) {
        return compilationUnit.toString();
    }

    /**
     * iterates over all statement, fields, annotations, method parameters and extended and
     * implemented interfaces and classes of javaSootClass
     * and returns the ReferenceTypeHandle for those elements
     */
    @Override
    public Set<ReferenceTypeHandle> getReferencedClasses() {
        return Set.of();
    }

    @Override
    public void set(JavaSootClass sootClass) {
        javaSootClass = sootClass;
    }
}
