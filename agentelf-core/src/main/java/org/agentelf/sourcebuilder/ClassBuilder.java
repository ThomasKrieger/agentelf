package org.agentelf.sourcebuilder;

import com.palantir.javapoet.*;
import com.palantir.javapoet.TypeSpec.Builder;
import lombok.Getter;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.javatype.JavaType;

import javax.lang.model.element.Modifier;
import java.util.*;


public class ClassBuilder implements WithReferencedTypes, JavaTypeBuilder, ConcreteJavaTypeBuilder {

  @Getter
  private final Set<ReferenceTypeHandle>  implementedTypes = new HashSet<>();
  @Getter
  private final Set<ReferenceTypeHandle> referencedTypes = new HashSet<>();
  private final Builder builder;
  private final String packageName;
  private final List<MethodSpec.Builder> pendingMethodBuilders = new LinkedList<>();
  private final List<FieldSpec> fields = new LinkedList<>();

  public ClassBuilder(ReferenceTypeHandle referenceTypeHandle) {
    this.builder = TypeSpec.classBuilder(referenceTypeHandle.name());
    builder.addModifiers(Modifier.PUBLIC);
    this.packageName = referenceTypeHandle.packageName();
  }

    private ClassBuilder(Builder builder, String packageName) {
        this.builder = builder;
        this.packageName = packageName;
    }

    public ClassBuilder copy() {
      ClassBuilder copy = new ClassBuilder(builder.build().toBuilder(),packageName);
      copy.implementedTypes.addAll(implementedTypes);
      copy.referencedTypes.addAll(referencedTypes);
      for (MethodSpec.Builder methodBuilder : pendingMethodBuilders) {
        copy.pendingMethodBuilders.add(methodBuilder.build().toBuilder());
      }
      copy.fields.addAll(fields);
      return copy;
  }

  public void addField(JavaType type, String name) {
    type.toReferenceType().ifPresent(referenceType -> referencedTypes.add(referenceType.toHandle()));
    FieldSpec field = FieldSpec.builder(
            type.toJavapoet(), name, Modifier.PRIVATE).build();
    fields.add(field);
    builder.addField(field);
  }

  public MethodBuilder addMethod(String name,
                                 List<FunctionArgument> boundArguments,
                                 JavaType returnType) {
    MethodSpec.Builder methodBuilder = createMethodBuilder(name, boundArguments, returnType);
    pendingMethodBuilders.add(methodBuilder);
    return new MethodBuilder(methodBuilder,this);
  }

  public String build() {
    for (MethodSpec.Builder methodBuilder : pendingMethodBuilders) {
      builder.addMethod(methodBuilder.build());
    }
    addConstructor();
    pendingMethodBuilders.clear();
    JavaFile javaFile = JavaFile.builder(packageName,builder.build())
            .build();
    return  javaFile.toString();
  }

  @Override
  public boolean isAbstract() {
    return false;
  }

  @Override
  public void add(ReferenceTypeHandle referenceTypeHandle) {
    referencedTypes.add(referenceTypeHandle);
  }

  private void addConstructor() {
    if (!fields.isEmpty()) {
      MethodSpec.Builder constructor = MethodSpec.constructorBuilder()
              .addModifiers(Modifier.PUBLIC);
      for (FieldSpec field : fields) {
        constructor.addParameter(field.type(), field.name());
        constructor.addStatement("this.$N = $N", field.name(), field.name());
      }
      builder.addMethod(constructor.build());
    }
  }

  private MethodSpec.Builder createMethodBuilder(String name,
                                                 List<FunctionArgument> boundArguments,
                                                 JavaType returnType) {
    MethodSpec.Builder methodBuilder = MethodSpec.methodBuilder(name)
        .addModifiers(Modifier.PUBLIC);
    if (returnType != null) {
      methodBuilder.returns(returnType.toJavapoet());
      addReferencedType(returnType);
    }
    if (boundArguments != null) {
      for (FunctionArgument argument : boundArguments) {
        argument.addToBuilder(methodBuilder);
        addReferencedType(argument.type());
      }
    }
    return methodBuilder;
  }

  private void addReferencedType(JavaType type) {
    if (type != null && type.toHandle() instanceof ReferenceTypeHandle referenceTypeHandle) {
      referencedTypes.add(referenceTypeHandle);
    }
  }

  @Override
  public Optional<InterfaceBuilder> asInterfaceBuilder() {
    return Optional.empty();
  }

  @Override
  public Optional<ConcreteJavaTypeBuilder> asConcreteJavaTypeBuilder() {
    return Optional.of(this);
  }

  @Override
  public void addSuperinterface(ReferenceTypeHandle parent) {
    referencedTypes.add(parent);
    implementedTypes.add(parent);
    builder.addSuperinterface(ClassName.get(parent.packageName(),parent.name()));
  }

}