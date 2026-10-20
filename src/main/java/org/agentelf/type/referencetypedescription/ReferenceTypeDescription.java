package org.agentelf.type.referencetypedescription;

import com.github.javaparser.ast.CompilationUnit;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.prompt.ProcessPrompt;

public interface ReferenceTypeDescription {

    void update(CompilationUnit parse);
    void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented,
                                  ProcessPrompt processPrompt);

    String asSource(ProcessPrompt processPrompt);
}
