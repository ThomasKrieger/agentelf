package org.agentelf.action.model;

import org.agentelf.CompareUtil;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.AgentelfModel;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.yaml.AgentelfModelParser;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class AgentelfModelToSourceModelTest {

    @ParameterizedTest
    @MethodSource("cases")
    void callShouldLeadToExpectedResult(ModelToExpectedJavaTypes modelToExpectedJavaTypes) throws IOException {
        JavaTypeRepo javaTypeRepo = new JavaTypeRepo();
        javaTypeRepo.getReferenceTypeRepo().addForImportLookupOnly(new ReferenceTypeHandle("java.lang" , "String"));
        AgentelfModelToSourceModel action = new AgentelfModelToSourceModel();
        try (InputStream inputStream = this.getClass().getResourceAsStream(modelToExpectedJavaTypes.modelFile())) {
            AgentelfModel model = new AgentelfModelParser().load(inputStream);
            ToSourceModel result = action.agentelfModelToSourceModel(model, javaTypeRepo);
            Set<ReferenceTypeHandle> createdReferenceTypeHandles = new HashSet<>(result.getAllTypeHandles());
            for(ExpectedJavaType  expectedJavaType : modelToExpectedJavaTypes.expectedJavaTypes()) {
                createdReferenceTypeHandles.remove(expectedJavaType.handle());
                TypeToSource type = result.getType(expectedJavaType.handle());
                new CompareUtil().compare(type.getSourceAsString(),this.getClass(),expectedJavaType.javaFile());
            }
            assertTrue(createdReferenceTypeHandles.isEmpty(),createdReferenceTypeHandles.toString());
        }
    }

    static Stream<ModelToExpectedJavaTypes> cases() {
        List<ModelToExpectedJavaTypes> result = new LinkedList<>();
        addTypeModel(result,"OneClass",  new ReferenceTypeHandle("org.agentelf.sourcebuilder","MethodBuilder"));
        addTypeModel(result,"OneInterface",  new ReferenceTypeHandle("org.agentelf.sourcebuilder","ITypeBuilder"));
        return result.stream();
    }

    private static void addTypeModel(List<ModelToExpectedJavaTypes> result,
                                     String name,
                                     ReferenceTypeHandle handle) {
        addSingleModel(result,"typemodel", name,handle);
    }

    private static void addSingleModel(List<ModelToExpectedJavaTypes> result,
                                       String modelName,
                                       String name,
                                       ReferenceTypeHandle handle ) {
        addModel(result,modelName, name, List.of(new ExpectedJavaType(handle,name)));
    }

    private static void addModel(List<ModelToExpectedJavaTypes> result,
                                       String modelName,
                                       String name,
                                       List<ExpectedJavaType> expectedTypes) {
        List<ExpectedJavaType> withModelName = new LinkedList<>();
        for(ExpectedJavaType expectedJavaType : expectedTypes) {
            withModelName.add(new ExpectedJavaType(expectedJavaType.handle(),
                    modelName  + "/" + expectedJavaType.javaFile()  + ".txt"));
        }
        result.add(  new ModelToExpectedJavaTypes( modelName  + "/" + name + ".yml" , withModelName));
    }

}
