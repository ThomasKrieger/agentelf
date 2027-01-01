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

public class RecordBuilder implements WithReferencedTypes, JavaTypeBuilder, ConcreteJavaTypeBuilder  {

  @Getter
  private final Set<ReferenceTypeHandle>  implementedTypes = new HashSet<>();
  @Getter
  private final Set<ReferenceTypeHandle> referencedTypes = new HashSet<>();
  private final Builder builder;
  private final String packageName;
  private final List<MethodSpec.Builder> pendingMethodBuilders = new LinkedList<>();
  private final  MethodSpec.Builder recordConstructor;

  public RecordBuilder(ReferenceTypeHandle referenceTypeHandle) {
    this.builder = TypeSpec.recordBuilder(referenceTypeHandle.name());
    builder.addModifiers(Modifier.PUBLIC);
    this.packageName = referenceTypeHandle.packageName();
    this.recordConstructor = MethodSpec.constructorBuilder();
  }

    private RecordBuilder(Builder builder, String packageName, MethodSpec.Builder recordConstructor) {
        this.builder = builder;
        this.packageName = packageName;
        this.recordConstructor = recordConstructor;
    }

  public RecordBuilder copy() {
    RecordBuilder copy = new RecordBuilder(builder.build().toBuilder(),
            packageName,
            recordConstructor.build().toBuilder());
    copy.implementedTypes.addAll(implementedTypes);
    copy.referencedTypes.addAll(referencedTypes);
    for (MethodSpec.Builder methodBuilder : pendingMethodBuilders) {
      copy.pendingMethodBuilders.add(methodBuilder.build().toBuilder());
    }
    return copy;
  }

    public void addField(JavaType type, String name) {
    type.toReferenceType().ifPresent(referenceType -> referencedTypes.add(referenceType.toHandle()));
    recordConstructor.addParameter( type.toJavapoet(), name);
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
    builder.recordConstructor(recordConstructor.build());
    pendingMethodBuilders.clear();
    JavaFile javaFile = JavaFile.builder(packageName,builder.build())
            .build();
    return javaFile.toString();
  }

  @Override
  public boolean isAbstract() {
    return false;
  }

  @Override
  public void add(ReferenceTypeHandle referenceTypeHandle) {
    referencedTypes.add(referenceTypeHandle);
  }

  private MethodSpec.Builder createMethodBuilder(String name, List<FunctionArgument> boundArguments,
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