package org.agentelf.model.type;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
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

    default TypeToSource createTypeToSource(String packageName,
                                            SourceBuilder sourceBuilder,
                                            ResolveJavaType resolveJavaType,
                                            JavaTypeRepo typeRepo) throws IOException {
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName, name());
        JAVA_TYPE_BUILDER javaTypeBuilder = createJavaTypeBuilder(packageName,sourceBuilder);
        TypeToSource typeToSource = new TypeToSource(handle,javaTypeBuilder);

        addTypeSpecificValues(packageName, resolveJavaType, javaTypeBuilder);

        if (methods() != null) {
            for (MethodModel method : methods()) {
                method.addToSourceModelType(packageName, typeRepo, typeToSource);
            }
        }
        if(prompt() != null) {
            typeToSource.setTypePrompt(prompt());
        }
        return typeToSource;
    }

}
