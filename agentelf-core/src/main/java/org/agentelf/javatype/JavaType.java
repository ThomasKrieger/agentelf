package org.agentelf.javatype;

import com.palantir.javapoet.TypeName;
import org.agentelf.handle.TypeHandle;

import java.util.List;
import java.util.Optional;

public interface JavaType {

    TypeHandle toHandle();
    TypeName toJavapoet();
    String simpleName();

    void addGenerics(List<JavaType> generics);
    void setIsArray();

    Optional<ReferenceType> toReferenceType();
}
