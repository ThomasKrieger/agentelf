package org.agentelf.model.tosource;

import com.palantir.javapoet.*;
import org.agentelf.handle.ReferenceTypeHandle;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class GetReferencedClassesFromTypeBuilder {

    public Set<ReferenceTypeHandle> getReferencedClasses(TypeSpec.Builder builder) {
        return collect(builder.build()).stream()
                .filter(typeName -> typeName instanceof ClassName)
                .map( typeName -> {
                    ClassName className = (ClassName) typeName;
                    return new ReferenceTypeHandle(className.packageName(),className.simpleName());
                }).collect(Collectors.toSet());
    }

    public  Set<TypeName> collect(TypeSpec type) {
        Set<TypeName> result = new LinkedHashSet<>();
        collect(type, result);
        return result;
    }

    private  void collect(
            TypeSpec type, Set<TypeName> result) {

        addType(type.superclass(), result);
        type.superinterfaces().forEach(t -> addType(t, result));
        type.typeVariables().forEach(t -> addType(t, result));
        type.annotations().forEach(a -> addAnnotation(a, result));

        for (FieldSpec field : type.fieldSpecs()) {
            addType(field.type(), result);
            field.annotations().forEach(a -> addAnnotation(a, result));
        }

        for (MethodSpec method : type.methodSpecs()) {
            addType(method.returnType(), result);
            method.parameters().forEach(p -> {
                addType(p.type(), result);
                p.annotations().forEach(a -> addAnnotation(a, result));
            });
            method.exceptions().forEach(t -> addType(t, result));
            method.typeVariables().forEach(t -> addType(t, result));
            method.annotations().forEach(a -> addAnnotation(a, result));
        }
        type.typeSpecs().forEach(t -> collect(t, result));
    }

    private static void addAnnotation(
            AnnotationSpec annotation, Set<TypeName> result) {
        result.add(annotation.type());
    }

    private static void addType(
            TypeName type, Set<TypeName> result) {
        result.add(type);

        if (type instanceof ParameterizedTypeName p) {
            addType(p.rawType(), result);
            p.typeArguments().forEach(t -> addType(t, result));
        } else if (type instanceof ArrayTypeName a) {
            addType(a.componentType(), result);
        } else if (type instanceof WildcardTypeName w) {
            w.upperBounds().forEach(t -> addType(t, result));
            w.lowerBounds().forEach(t -> addType(t, result));
        } else if (type instanceof TypeVariableName v) {
            v.bounds().forEach(t -> addType(t, result));
        }
    }

}
