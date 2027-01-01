package org.agentelf.model.javamodel;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.model.ModelElement;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.target.source.TargetSourceModel;
import org.agentelf.target.source.TargetSourceType;

import java.io.IOException;
import java.util.List;

public interface JavaTypeModel<JAVA_TYPE_BUILDER extends JavaTypeBuilder> extends ModelElement {

    String name();
    String prompt();
    List<MethodModel> methods();
    JAVA_TYPE_BUILDER createJavaTypeBuilder(String packageName);

    void addTypeSpecificValues(String packageName,
                               TargetSourceModel targetSourceModel,
                               ResolveJavaType resolveJavaType,
                               JAVA_TYPE_BUILDER javaTypeBuilder);

    @Override
    default void addToTargetSourceModel(String packageName,
                                TargetSourceModel targetSourceModel,
                                ResolveJavaType resolveJavaType) throws IOException {
        JAVA_TYPE_BUILDER javaTypeBuilder = createJavaTypeBuilder(packageName);
        TargetSourceType targetSourceType = new TargetSourceType(new ReferenceTypeHandle(packageName,name()),javaTypeBuilder);
        targetSourceModel.add(targetSourceType);
        resolveJavaType.getTypeRepo().getReferenceTypeRepo().add(targetSourceType);
        addTypeSpecificValues(packageName, targetSourceModel, resolveJavaType, javaTypeBuilder);
        if (methods() != null) {
            for (MethodModel method : methods()) {
                method.addToSourceModelType(packageName, resolveJavaType.getTypeRepo(), targetSourceType);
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
