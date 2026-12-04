package org.agentelf.model.functional;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.sourcebuilder.JavaTypeBuilder;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.List;
import java.util.Set;

public record Variations(String name, List<String> either) implements AlgebraicDataType {
    @Override
    public void addToBuilder(String packageName,
                             SourceBuilder sourceBuilder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType,
                             Set<NotYetBuiltToInterface> notYetBuilt) {
        ReferenceTypeHandle interfaceName = new ReferenceTypeHandle(packageName, name);
        sourceBuilder.newInterface(packageName,name);
        for(String implementing : either) {
            JavaTypeBuilder impl = sourceBuilder.get(packageName, implementing);
            if(impl == null) {
                notYetBuilt.add(new NotYetBuiltToInterface(implementing,interfaceName));
            } else {
                impl.addSuperinterface(interfaceName);
            }
        }
    }
}
