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
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static org.springframework.test.util.AssertionErrors.assertTrue;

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
            assertTrue(createdReferenceTypeHandles.toString(),createdReferenceTypeHandles.isEmpty());
        }
    }

    static Stream<ModelToExpectedJavaTypes> cases() {
        return Stream.of(
            new ModelToExpectedJavaTypes( "OneClass.yml" ,
                    List.of(new ExpectedJavaType(
                            new ReferenceTypeHandle("org.agentelf.sourcebuilder","MethodBuilder"),
                            "OneClass.txt"))),
                new ModelToExpectedJavaTypes( "OneInterface.yml" ,
                        List.of(new ExpectedJavaType(
                                new ReferenceTypeHandle("org.agentelf.sourcebuilder","ITypeBuilder"),
                                "OneInterface.txt")))
        );
    }

}
