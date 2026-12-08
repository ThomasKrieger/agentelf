package org.agentelf.model.tosource;

import com.github.javaparser.ast.CompilationUnit;
import lombok.Data;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.CompilationUnitWrapper;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.model.function.MethodWithPrompt;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.javatype.referencetypedescription.ReferenceTypeDescription;
import sootup.java.core.JavaSootClass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

@Data
public class TypeToSource implements ReferenceTypeDescription {

   private final ReferenceTypeHandle referenceTypeHandle;
   private JavaTypeBuilder typeSpecBuilder;
   private final Map<MethodHandle, MethodWithPrompt> methodHandleToPrompt = new HashMap<>();
   private CompilationUnit updatedSource;
   private String typePrompt;

   public TypeToSource(ReferenceTypeHandle referenceTypeHandle,
                       JavaTypeBuilder typeSpecBuilder) {
      this.referenceTypeHandle = referenceTypeHandle;
       this.typeSpecBuilder = typeSpecBuilder;
   }

   public Map<MethodHandle,MethodWithPrompt> getAllMethodsToBeImplemented(ReferenceTypeRepo referenceTypeRepo) {
       Map<MethodHandle,MethodWithPrompt> fromSuperTypes =  referenceTypeRepo.getAllMethodsToBeImplemented(referenceTypeHandle);
       fromSuperTypes.putAll(methodHandleToPrompt);
       return fromSuperTypes;
   }

   public boolean hasTypePrompt() {
      return (typePrompt != null && !typePrompt.isBlank());
   }

   public String getTypePrompt() {
      return typePrompt == null ? "" :  typePrompt + System.lineSeparator();
   }

   public boolean isAbstract(JavaParserWrapper javaParserWrapper) throws IOException {
      if(updatedSource != null) {
         return new CompilationUnitWrapper(updatedSource).isAbstract();
      }
      return typeSpecBuilder.isAbstract();
   }

   public String getSourceAsString() {
      if(updatedSource != null) {
         return updatedSource.toString();
      }
      return typeSpecBuilder.build();
   }

   @Override
   public void update(CompilationUnit parse) {
      updatedSource = parse;
   }

   public void update(String parse) throws IOException {
      updatedSource = new JavaParserWrapper().parse(parse).getCompilationUnit();
   }

   @Override
   public void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented) {
      methodHandleToPrompt.forEach(methodsToBeImplemented::add);
   }

   @Override
   public String asSource() {
      return getSourceAsString();
   }

   @Override
   public Set<ReferenceTypeHandle> getReferencedClasses() {
      return typeSpecBuilder.getReferencedTypes();
   }

   @Override
   public void set(JavaSootClass sootClass) {

   }

   public void resetTypeSpecBuilder(JavaTypeBuilder typeSpecBuilder) {
      this.typeSpecBuilder = typeSpecBuilder;
   }

   public String withAllMethods(Map<MethodHandle, MethodWithPrompt> allMethods,
                                Function<String,String> processPrompt) {
      for(MethodWithPrompt methodWithPrompt : allMethods.values()) {
         methodWithPrompt.addToBuilder(typeSpecBuilder,processPrompt);
      }

      return typeSpecBuilder.build();
   }

    public String withDeclaredMethods() {
       for(MethodWithPrompt methodWithPrompt : methodHandleToPrompt.values()) {
          methodWithPrompt.addToBuilder(typeSpecBuilder,TypeToSource::setPromptToBlank);
       }

       return typeSpecBuilder.build();
    }

   private static String setPromptToBlank(String in) {
      return "";
   }

}
