package org.agentelf.model.javamodel;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.model.ModelElement;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.target.source.TargetSourceModel;
import org.agentelf.target.source.TargetSourceType;

import java.io.IOException;
import java.util.List;

public interface JavaTypeModel<JAVA_TYPE_BUILDER extends JavaTypeBuilder> extends ModelElement {

    String name();
    String prompt();
    List<MethodModel> methods();
    JAVA_TYPE_BUILDER createJavaTypeBuilder(String packageName, SourceBuilder sourceBuilder);

    void addTypeSpecificValues(String packageName,
                               SourceBuilder sourceBuilder,
                               ResolveJavaType resolveJavaType,
                               JAVA_TYPE_BUILDER javaTypeBuilder);

    default void addToBuilder(String packageName,
                      SourceBuilder sourceBuilder,
                      ResolveJavaType resolveJavaType) {
        JAVA_TYPE_BUILDER javaTypeBuilder = createJavaTypeBuilder(packageName,sourceBuilder);
        addTypeSpecificValues(packageName, sourceBuilder, resolveJavaType, javaTypeBuilder);
    }

    @Override
    default void addElementsWithPromptToSourceModel(String packageName,
                                                    JavaTypeRepo typeRepo,
                                                    TargetSourceModel targetSourceModel) throws IOException {
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName, name());
        TargetSourceType targetSourceType = targetSourceModel.getType(handle);
        if (methods() != null) {
            for (MethodModel method : methods()) {
                method.addToSourceModelType(packageName, typeRepo, targetSourceType);
            }
        }
        if(prompt() != null) {
            targetSourceType.setTypePrompt(prompt());
        }
    }

    @Override
    default void addFullyQualifiedName(String packageName, ReferenceTypeRepo referenceTypeRepo) {
        referenceTypeRepo.addForImportLookupOnly(new ReferenceTypeHandle(packageName,name()));
    }

}
