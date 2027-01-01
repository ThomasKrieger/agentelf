package org.agentelf.model.javamodel;

import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.ClassBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.List;

public record ClassModel(String name,
                         String prompt,
                         List<FieldModel> fields,
                         List<MethodModel> methods) implements JavaTypeModel<ClassBuilder> {


    @Override
    public ClassBuilder createJavaTypeBuilder(String packageName,
                                              SourceBuilder sourceBuilder) {
        return sourceBuilder.newClass(packageName, name);
    }

    @Override
    public void addTypeSpecificValues(String packageName,
                                      SourceBuilder sourceBuilder,
                                      ResolveJavaType resolveJavaType,
                                      ClassBuilder javaTypeBuilder) {
        if (fields != null) {
            for (FieldModel field : fields) {
                field.addToBuilder(packageName, javaTypeBuilder, resolveJavaType);
            }
        }
    }

}
