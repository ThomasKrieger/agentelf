
package org.agentelf.javatype.referencetypedescription;

import com.github.javaparser.ast.CompilationUnit;
import lombok.Getter;
import org.agentelf.handle.ReferenceTypeHandle;

import java.util.Optional;


public class FromSource implements ReferenceTypeDescription, SourceDescription {

    @Getter
    private final ReferenceTypeHandle handle;
    private final CompilationUnit compilationUnit;
    private RelationDescription relationDescription;

    public FromSource(ReferenceTypeHandle handle, CompilationUnit compilationUnit) {
        this.handle = handle;
        this.compilationUnit = compilationUnit;
    }

    @Override
    public void update(ReferenceTypeDescription referenceTypeDescription) {
        referenceTypeDescription
                .asRelationDescription()
                .ifPresent( relationDescription -> this.relationDescription = relationDescription);
    }

    @Override
    public Optional<RelationDescription> asRelationDescription() {
        return Optional.ofNullable(relationDescription);
    }

    @Override
    public Optional<SourceDescription> asSourceDescription() {
        return Optional.of(this);
    }

    @Override
    public String asSource() {
        return compilationUnit.toString();
    }

    @Override
    public void implemets(ReferenceTypeHandle handle) {
        throw new RuntimeException("currently not supported");
    }
}
