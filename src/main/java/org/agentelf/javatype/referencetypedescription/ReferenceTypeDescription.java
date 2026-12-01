package org.agentelf.javatype.referencetypedescription;

import com.github.javaparser.ast.CompilationUnit;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.ReferenceTypeHandle;
import sootup.java.core.JavaSootClass;

import java.util.Set;

public interface ReferenceTypeDescription {

    void update(CompilationUnit parse);
    void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented);
    String asSource();
    Set<ReferenceTypeHandle> getReferencedClasses();
    void set(JavaSootClass sootClass);

}
