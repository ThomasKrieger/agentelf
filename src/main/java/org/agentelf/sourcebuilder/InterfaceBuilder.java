package org.agentelf.sourcebuilder;

import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeSpec;
import com.palantir.javapoet.TypeSpec.Builder;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.type.Type;

import javax.lang.model.element.Modifier;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class InterfaceBuilder implements WithReferencedTypes{

  private final Set<ReferenceTypeHandle> referencedTypes = new HashSet<>();
  private final String packageName;
  private final Builder builder;
  private final List<MethodSpec.Builder> pendingMethodBuilders = new LinkedList<>();

  public InterfaceBuilder(ReferenceTypeHandle referenceTypeHandle) {
    this.builder = TypeSpec.interfaceBuilder(referenceTypeHandle.name());
    builder.addModifiers(Modifier.PUBLIC);
    this.packageName = referenceTypeHandle.packageName();
  }

  public AbstractMethodBuilder addAbstractMethod(String name, List<FunctionArgument> boundArguments,
      Type returnType) {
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

  public SourceAndReferencedTypeHandles build() {
    for (MethodSpec.Builder methodBuilder : pendingMethodBuilders) {
      builder.addMethod(methodBuilder.build());
    }
    JavaFile javaFile = JavaFile.builder(packageName,builder.build())
            .build();
    return new SourceAndReferencedTypeHandles(javaFile.toString(), referencedTypes);
  }
}