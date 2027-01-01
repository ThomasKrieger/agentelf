package org.agentelf.sourcebuilder;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeSpec;
import com.palantir.javapoet.TypeSpec.Builder;
import lombok.Getter;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.javatype.JavaType;

import javax.lang.model.element.Modifier;
import java.util.*;

public class InterfaceBuilder implements WithReferencedTypes, JavaTypeBuilder {

  @Getter
  private final Set<ReferenceTypeHandle>  implementedTypes = new HashSet<>();
  @Getter
  private final Set<ReferenceTypeHandle> referencedTypes = new HashSet<>();
  private final String packageName;
  private final Builder builder;
  private final List<MethodSpec.Builder> pendingMethodBuilders = new LinkedList<>();

  public InterfaceBuilder(ReferenceTypeHandle referenceTypeHandle) {
    this.builder = TypeSpec.interfaceBuilder(referenceTypeHandle.name());
    builder.addModifiers(Modifier.PUBLIC);
    this.packageName = referenceTypeHandle.packageName();
  }

  private InterfaceBuilder(Builder builder, String packageName) {
    this.builder = builder;
    this.packageName = packageName;
  }

  public InterfaceBuilder copy() {
    InterfaceBuilder copy = new InterfaceBuilder(builder.build().toBuilder(), packageName);
    copy.implementedTypes.addAll(implementedTypes);
    copy.referencedTypes.addAll(referencedTypes);
    for (MethodSpec.Builder methodBuilder : pendingMethodBuilders) {
      copy.pendingMethodBuilders.add(methodBuilder.build().toBuilder());
    }
    return copy;
  }



  public AbstractMethodBuilder addAbstractMethod(String name, List<FunctionArgument> boundArguments,
      JavaType returnType) {
    MethodSpec.Builder methodBuilder = MethodSpec.methodBuilder(name)
        .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT);
    if (boundArguments != null) {
      for (FunctionArgument argument : boundArguments) {
        argument.addToBuilder(methodBuilder);
        if (argument.type() != null
            && argument.type().toHandle() instanceof ReferenceTypeHandle refHandle) {
          referencedTypes.add(refHandle);
        }
      }
    }
    if (returnType != null) {
      methodBuilder.returns(returnType.toJavapoet());
      if (returnType.toHandle() instanceof ReferenceTypeHandle refHandle) {
        referencedTypes.add(refHandle);
      }
    }
    pendingMethodBuilders.add(methodBuilder);
    return new AbstractMethodBuilder(methodBuilder,this);
  }

  @Override
  public void add(ReferenceTypeHandle referenceTypeHandle) {
    referencedTypes.add(referenceTypeHandle);
  }

  public String build() {
    for (MethodSpec.Builder methodBuilder : pendingMethodBuilders) {
      builder.addMethod(methodBuilder.build());
    }
    JavaFile javaFile = JavaFile.builder(packageName,builder.build())
            .build();
    return javaFile.toString();
  }

  @Override
  public boolean isAbstract() {
    return true;
  }

  @Override
  public Optional<InterfaceBuilder> asInterfaceBuilder() {
    return Optional.of(this);
  }

  @Override
  public Optional<ConcreteJavaTypeBuilder> asConcreteJavaTypeBuilder() {
    return Optional.empty();
  }

  @Override
  public void addSuperinterface(ReferenceTypeHandle parent) {
    referencedTypes.add(parent);
    implementedTypes.add(parent);
    builder.addSuperinterface(ClassName.get(parent.packageName(),parent.name()));
  }

}