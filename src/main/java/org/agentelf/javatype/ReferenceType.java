package org.agentelf.javatype;

import com.palantir.javapoet.ArrayTypeName;
import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.ParameterizedTypeName;
import com.palantir.javapoet.TypeName;
import lombok.Getter;
import org.agentelf.handle.ReferenceTypeHandle;

import java.util.List;
import java.util.Optional;

@Getter
public class ReferenceType implements JavaType {

    @Getter
    private final String packageName;
    @Getter
    private final String name;
    private boolean isArray;
    private List<JavaType> generics;

    public ReferenceType(String packageName,
                         String name) {
        this.packageName = packageName;
        this.name = name;
    }

    @Override
    public ReferenceTypeHandle toHandle() {
        return new ReferenceTypeHandle(packageName,name);
    }



    @Override
    public TypeName toJavapoet() {
        TypeName typeName =  ClassName.get(packageName,name);
        if(generics != null) {
            typeName = ParameterizedTypeName.get(
                    ClassName.get(packageName,name) ,
                    generics.stream().map(JavaType::toJavapoet).toList().toArray(new TypeName[0]));
        }
        if(isArray) {
            typeName =  ArrayTypeName.of(typeName);
        }
        return typeName;
    }

    @Override
    public String simpleName() {
        return name;
    }

    @Override
    public void addGenerics(List<JavaType> generics) {
        this.generics = generics;

    }

    @Override
    public Optional<ReferenceType> toReferenceType() {
        return Optional.of(this);
    }

    @Override
    public void setIsArray() {
        this.isArray = true;
    }

}
