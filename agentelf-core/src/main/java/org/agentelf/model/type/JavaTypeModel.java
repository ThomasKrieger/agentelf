package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.tosource.ToSourceModel;
import org.agentelf.tosource.TypeToSource;

import java.io.IOException;
import java.util.List;

public interface JavaTypeModel<JAVA_TYPE_BUILDER extends JavaTypeBuilder> extends TypeModel {


    String prompt();
    List<MethodModel> methods();
    JAVA_TYPE_BUILDER createJavaTypeBuilder(String packageName, SourceBuilder sourceBuilder);

    void addTypeSpecificValues(String packageName,
                               ResolveJavaType resolveJavaType,
                               JAVA_TYPE_BUILDER javaTypeBuilder);

    default void addToBuilder(String packageName,
                      SourceBuilder sourceBuilder,
                      ResolveJavaType resolveJavaType) {
        JAVA_TYPE_BUILDER javaTypeBuilder = createJavaTypeBuilder(packageName,sourceBuilder);
        addTypeSpecificValues(packageName, resolveJavaType, javaTypeBuilder);
    }

    @Override
    default void addElementsWithPromptToSourceModel(String packageName,
                                                    JavaTypeRepo typeRepo,
                                                    ToSourceModel toSourceModel) throws IOException {
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName, name());
        TypeToSource typeToSource = toSourceModel.getType(handle);
        if (methods() != null) {
            for (MethodModel method : methods()) {
                method.addToSourceModelType(packageName, typeRepo, typeToSource);
            }
        }
        if(prompt() != null) {
            typeToSource.setTypePrompt(prompt());
        }
    }

}
