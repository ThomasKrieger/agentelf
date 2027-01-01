package org.agentelf.model.javamodel;

import org.agentelf.model.ResolveJavaType;
import org.agentelf.model.method.MethodModel;
import org.agentelf.sourcebuilder.RecordBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;
import org.agentelf.target.source.TargetSourceModel;

import java.util.List;

public record RecordModel(String name,
                          String prompt,
                          List<FieldModel> fields,
                          List<MethodModel> methods) implements JavaTypeModel<RecordBuilder> {


    @Override
    public RecordBuilder createJavaTypeBuilder(String packageName) {
        return new SourceBuilder().newRecord(packageName, name);
    }

    @Override
    public void addTypeSpecificValues(String packageName,
                                      TargetSourceModel targetSourceModel,
                                      ResolveJavaType resolveJavaType,
                                      RecordBuilder javaTypeBuilder) {
        if (fields != null) {
            for (FieldModel field : fields) {
                field.addToBuilder(packageName, javaTypeBuilder, resolveJavaType);
            }
        }
    }
}
