package org.agentelf.sourcebuilder;

import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeSpec;
import com.palantir.javapoet.TypeSpec.Builder;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.type.Type;

import javax.lang.model.element.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ClassBuilder {

  private final Set<ReferenceTypeHandle> referencedTypes = new HashSet<>();
  private final Builder builder;
  private final String packageName;
  private final List<MethodSpec.Builder> pendingMethodBuilders = new ArrayList<>();

  public ClassBuilder(ReferenceTypeHandle referenceTypeHandle) {
    this.builder = TypeSpec.classBuilder(referenceTypeHandle.name());
    builder.addModifiers(Modifier.PUBLIC);
    this.packageName = referenceTypeHandle.packageName();
  }

  public void addField(Type type, String name) {
      builder.addField(type.toJavapoet(), name, Modifier.PRIVATE);
  }

  public MethodBodyBuilder addMethod(String name, List<FunctionArgument> boundArguments,
      Type returnType) {
    MethodSpec.Builder methodBuilder = createMethodBuilder(name, boundArguments, returnType);
    pendingMethodBuilders.add(methodBuilder);
    return new MethodBodyBuilder(methodBuilder);
  }

  public SourceAndReferencedTypeHandles build() {
    for (MethodSpec.Builder methodBuilder : pendingMethodBuilders) {
      builder.addMethod(methodBuilder.build());
    }
    pendingMethodBuilders.clear();
    JavaFile javaFile = JavaFile.builder(packageName,builder.build())
            .build();
    return new SourceAndReferencedTypeHandles(javaFile.toString(), referencedTypes);
  }

  private MethodSpec.Builder createMethodBuilder(String name, List<FunctionArgument> boundArguments,
      Type returnType) {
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

  private void addReferencedType(Type type) {
    if (type != null && type.toHandle() instanceof ReferenceTypeHandle referenceTypeHandle) {
      referencedTypes.add(referenceTypeHandle);
    }
  }
}