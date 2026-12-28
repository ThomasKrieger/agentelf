package org.agentelf.tosource;

import com.github.javaparser.ast.CompilationUnit;
import lombok.Data;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.CompilationUnitWrapper;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.javatype.referencetypedescription.ReferenceTypeDescription;
import org.agentelf.javatype.referencetypedescription.RelationDescription;
import org.agentelf.javatype.referencetypedescription.SourceDescription;
import org.agentelf.model.method.MethodWithPrompt;
import org.agentelf.sourcebuilder.JavaTypeBuilder;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

@Data
public class TypeToSource implements ReferenceTypeDescription, RelationDescription, SourceDescription {

   private final ReferenceTypeHandle handle;
   private JavaTypeBuilder typeSpecBuilder;
   private final Map<MethodHandle, MethodWithPrompt> methodHandleToPrompt = new HashMap<>();
   private CompilationUnit updatedSource;
   private String typePrompt;

   public TypeToSource(ReferenceTypeHandle handle,
                       JavaTypeBuilder typeSpecBuilder) {
      this.handle = handle;
       this.typeSpecBuilder = typeSpecBuilder;
   }

   public Map<MethodHandle,MethodWithPrompt> getAllMethodsToBeImplemented(ReferenceTypeRepo referenceTypeRepo) {
       Map<MethodHandle,MethodWithPrompt> fromSuperTypes =  referenceTypeRepo.getAllMethodsToBeImplemented(handle);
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
   public void update(ReferenceTypeDescription referenceTypeDescription) {
      // Nothing to do
   }

   @Override
   public Optional<RelationDescription> asRelationDescription() {
      return Optional.of(this);
   }

   @Override
   public Optional<SourceDescription> asSourceDescription() {
      return Optional.of(this);
   }

   @Override
   public Set<ReferenceTypeHandle> getImplementedTypes() {
      return  typeSpecBuilder.getImplementedTypes();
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
   public void implemets(ReferenceTypeHandle handle) {
      typeSpecBuilder.addSuperinterface(handle);
   }

   @Override
   public Set<ReferenceTypeHandle> getReferencedClasses() {
      return typeSpecBuilder.getReferencedTypes();
   }


   public void update(String parse) throws IOException {
      updatedSource = new JavaParserWrapper().parse(parse).getCompilationUnit();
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
