package org.agentelf.action.model;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.model.javamodel.JavaModel;
import org.agentelf.target.source.TargetSourceModel;
import org.agentelf.target.source.TargetSourceType;
import org.agentelf.yaml.GenericYAMLParser;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static org.agentelf.NormalizeUtil.normalize;
import static org.agentelf.NormalizeUtil.normalizeFromResources;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class ModelContainerToSourceTest {

    @ParameterizedTest
    @MethodSource("cases")
    void callShouldLeadToExpectedResult(ModelToExpectedJavaTypes modelToExpectedJavaTypes) throws IOException {
        JavaTypeRepo javaTypeRepo = new JavaTypeRepo();
        javaTypeRepo.getReferenceTypeRepo().addForImportLookupOnly(new ReferenceTypeHandle("java.lang" , "String"));
        ModelContainerToTargetSourceModel action = new ModelContainerToTargetSourceModel();
        try (Reader reader = new InputStreamReader(this.getClass().getResourceAsStream(modelToExpectedJavaTypes.modelFile()))) {
            JavaModel model = new GenericYAMLParser<>(JavaModel.class).parse(reader);
            TargetSourceModel result = action.modelContainerToTargetSourceModel(model, javaTypeRepo);
            Set<ReferenceTypeHandle> createdReferenceTypeHandles = new HashSet<>(result.getAllTypeHandles());
            for(ExpectedJavaType  expectedJavaType : modelToExpectedJavaTypes.expectedJavaTypes()) {
                createdReferenceTypeHandles.remove(expectedJavaType.handle());
                TargetSourceType type = result.getType(expectedJavaType.handle());
                assertEquals(normalize(type.getSourceAsString()),normalizeFromResources(this.getClass(),expectedJavaType.javaFile()));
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
