package org.agentelf.type.referencetypedescription;

import com.github.javaparser.ast.CompilationUnit;
import lombok.AllArgsConstructor;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.prompt.ProcessPrompt;

@AllArgsConstructor
public class FromSource implements ReferenceTypeDescription {

    private final ReferenceTypeHandle handle;
    private CompilationUnit compilationUnit;

    @Override
    public void update(CompilationUnit parse) {
        compilationUnit = parse;
    }

    @Override
    public void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented,
                                            ProcessPrompt processPrompt) {

    }

    @Override
    public String asSource(ProcessPrompt processPrompt) {
        return compilationUnit.toString();
    }


}
