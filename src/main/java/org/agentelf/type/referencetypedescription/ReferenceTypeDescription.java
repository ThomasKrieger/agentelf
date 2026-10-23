package org.agentelf.type.referencetypedescription;

import com.github.javaparser.ast.CompilationUnit;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.prompt.ProcessPrompt;
import sootup.java.core.JavaSootClass;

import java.util.Set;

public interface ReferenceTypeDescription {

    void update(CompilationUnit parse);
    void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented,
                                     ProcessPrompt processPrompt);

    /**
     * Used for two cases:
     * Get The Prompt to create the class
     * Get The Source for additional Classes
     *
     */
    String asSourceOrWithPrompt(ProcessPrompt processPrompt);
    Set<ReferenceTypeHandle> getReferencedClasses();
    void set(JavaSootClass sootClass);

}
