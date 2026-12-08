package org.agentelf.model.functional;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.AgentelfModel;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.javatype.ReferenceTypeRepo;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record FunctionalModel(String type,
                              @JsonProperty("package") String packageName,
                              String target,
                              List<Variations> variations,
                              List<Immutable> immutables,
                              List<FunctionWithPrompt> functions) implements AgentelfModel {

    public void addToBuilder(SourceBuilder sourceBuilder,
                             ResolveJavaType resolveJavaType) {
        Set<NotYetBuiltToInterface> notYetBuilt = new HashSet<>();
        if(immutables != null) {
            for(Immutable type : immutables) {
                type.addToBuilder(packageName,sourceBuilder, resolveJavaType,notYetBuilt);
            }
        }
        if(variations != null) {
            for(Variations type : variations) {
                type.addToBuilder(packageName,sourceBuilder, resolveJavaType,notYetBuilt);
            }
        }
        for(NotYetBuiltToInterface notYet : notYetBuilt) {
            JavaTypeBuilder impl = sourceBuilder.get(packageName, notYet.notYetBuilt());
            if(impl == null){
                impl = sourceBuilder.newClass(packageName, notYet.notYetBuilt());
                impl.addSuperinterface(notYet.parent());
            }
        }

    }

    public void addPromptAndFunctionsOrMethodsToSourceModel(JavaTypeRepo typeRepo, ToSourceModel model) throws IOException {
        if(functions != null) {
            for(FunctionWithPrompt function : functions) {
                function.toFunction(packageName,typeRepo).addAsFunction(model);
            }
        }
    }

    public void addTypesToRepo(ReferenceTypeRepo referenceTypeRepo) {
        if(immutables != null) {
            for(Immutable type : immutables) {
                 referenceTypeRepo.addForImportLookupOnly(new ReferenceTypeHandle(packageName,type.name()));
            }
        }
        if(variations != null) {
            for(Variations type : variations) {
                referenceTypeRepo.addForImportLookupOnly(new ReferenceTypeHandle(packageName,type.name()));
                for(String implementing : type.either()) {
                    referenceTypeRepo.addForImportLookupOnly(new ReferenceTypeHandle(packageName,implementing));
                }
            }
        }
        addInheritanceToRepo(referenceTypeRepo);
    }

    private void addInheritanceToRepo(ReferenceTypeRepo referenceTypeRepo) {
        if(variations != null) {
            for(Variations type : variations) {
                for(String implementing : type.either()) {
                    referenceTypeRepo.addInheritanceRelation(new ReferenceTypeHandle(packageName,type.name()),
                            new ReferenceTypeHandle(packageName,implementing));
                }
            }
        }
        if(immutables != null) {
            for(Immutable type : immutables) {
                referenceTypeRepo.addType(new ReferenceTypeHandle(packageName,type.name()));
            }
        }
    }

}
