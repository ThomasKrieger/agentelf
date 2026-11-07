package org.agentelf.model.tosource;

import com.github.javaparser.ast.CompilationUnit;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.TypeSpec;
import lombok.Data;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.CompilationUnitWrapper;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.function.MethodWithPrompt;
import org.agentelf.prompt.ProcessPrompt;
import org.agentelf.prompt.PromptType;
import org.agentelf.type.ReferenceTypeRepo;
import org.agentelf.type.referencetypedescription.ReferenceTypeDescription;
import sootup.java.core.JavaSootClass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Data
public class TypeToSource implements ReferenceTypeDescription {

   private final ReferenceTypeHandle referenceTypeHandle;
   private final TypeSpec.Builder typeSpecBuilder;
   private final Map<MethodHandle, MethodWithPrompt> methodHandleToPrompt = new HashMap<>();
   private CompilationUnit updatedSource;
   private String typePrompt;
   public TypeToSource(ReferenceTypeHandle referenceTypeHandle,
                       TypeSpec.Builder typeSpecBuilder) {
      this.referenceTypeHandle = referenceTypeHandle;
       this.typeSpecBuilder = typeSpecBuilder;
   }

   public Map<MethodHandle,MethodWithPrompt> getAllMethodsToBeImplemented(ReferenceTypeRepo referenceTypeRepo, PromptType promptType) {
       Map<MethodHandle,MethodWithPrompt> fromSuperTypes =  referenceTypeRepo.getAllMethodsToBeImplemented(referenceTypeHandle,promptType);
       fromSuperTypes.putAll(methodHandleToPrompt);
       return fromSuperTypes;
   }

   public boolean isAbstract(JavaParserWrapper javaParserWrapper) throws IOException {
       return toCompilationUnitWrapper(javaParserWrapper).isAbstract();
   }

   public String getSourceAsString() {
      if(updatedSource != null) {
         return updatedSource.toString();
      }
      JavaFile javaFile = JavaFile.builder(referenceTypeHandle.packageName(),typeSpecBuilder.build())
              .build();
      return javaFile.toString();
   }

   @Override
   public void update(CompilationUnit parse) {
      updatedSource = parse;
   }

   public void update(String parse) throws IOException {
      updatedSource = new JavaParserWrapper().parse(parse).getCompilationUnit();
   }

   @Override
   public void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented,
                                           ProcessPrompt processPrompt) {
      methodHandleToPrompt.forEach(methodsToBeImplemented::add);
   }

   @Override
   public String asSourceOrWithPrompt(ProcessPrompt processPrompt) {
      return getSourceAsString();
   }

   @Override
   public Set<ReferenceTypeHandle> getReferencedClasses() {
      return new GetReferencedClassesFromTypeBuilder().getReferencedClasses(typeSpecBuilder);
   }

   @Override
   public void set(JavaSootClass sootClass) {

   }

   public String withAllMethods(Map<MethodHandle, MethodWithPrompt> allMethods) {
      for(MethodWithPrompt methodWithPrompt : allMethods.values()) {
         methodWithPrompt.addToBuilder(typeSpecBuilder);
      }
      JavaFile javaFile = JavaFile.builder(referenceTypeHandle.packageName(),typeSpecBuilder.build())
              .build();
      return javaFile.toString();
   }

   private CompilationUnitWrapper toCompilationUnitWrapper(JavaParserWrapper javaParserWrapper) throws IOException {
      if(updatedSource != null) {
         return new CompilationUnitWrapper(updatedSource);
      }
      JavaFile javaFile = JavaFile.builder(referenceTypeHandle.packageName(),typeSpecBuilder.build())
              .build();
      return  javaParserWrapper.parse(javaFile.toString());
   }

}
