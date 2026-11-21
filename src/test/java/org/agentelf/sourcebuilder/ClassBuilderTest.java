package org.agentelf.sourcebuilder;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.TypeName;
import org.agentelf.CompareUtil;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.handle.TypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.type.Type;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ClassBuilderTest {

    @Test
    void buildWithNoMethodsReturnsEmptyClassAndNoReferencedTypes() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("empty" , "EmptyClass"));
        SourceAndReferencedTypeHandles result = classBuilder.build();
        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/EmptyClass.txt");
    }

    @Test
    void addMethodWithNullArgumentsAndNullReturnTypeDefaultsToVoidAndNoParameters() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassVoid"));

        MethodBodyBuilder bodyBuilder = classBuilder.addMethod("doWork", null, null);
        assertNotNull(bodyBuilder);

        SourceAndReferencedTypeHandles result = classBuilder.build();
        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassVoid.txt");
    }

    @Test
    void addMethodWithEmptyArgumentsAndNonReferenceReturnTypeDoesNotCollectReferencedTypes() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassInt"));
        TypeHandle primitiveHandle = () -> "0";
        Type intType = stubType(TypeName.INT, primitiveHandle);

        MethodBodyBuilder bodyBuilder = classBuilder.addMethod("getCount", Collections.emptyList(), intType);
        assertNotNull(bodyBuilder);

        SourceAndReferencedTypeHandles result = classBuilder.build();

        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassInt.txt");
    }




    @Test
    void addMethodWithReferenceReturnTypeAndMixedArgumentsCollectsOnlyReferenceTypes() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassObjects"));
        ReferenceTypeHandle stringHandle = new ReferenceTypeHandle("java.lang", "String");
        ReferenceTypeHandle listHandle = new ReferenceTypeHandle("java.util", "List");
        Type stringType = stubType(ClassName.get("java.lang", "String"), stringHandle);
        Type listType = stubType(ClassName.get("java.util", "List"), listHandle);
        Type intType = stubType(TypeName.INT, null);

        List<FunctionArgument> arguments = List.of(
                FunctionArgument.builder().type(listType).name("items").build(),
                FunctionArgument.builder().type(intType).name("index").build()
        );

        MethodBodyBuilder bodyBuilder = classBuilder.addMethod("findItem", arguments, stringType);
        assertNotNull(bodyBuilder);

        SourceAndReferencedTypeHandles result = classBuilder.build();

        assertEquals(Set.of(stringHandle, listHandle), result.referencedTypes());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassObjects.txt");
    }

    @Test
    void addIntField() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassFieldInt"));
        TypeHandle primitiveHandle = () -> "0";
        Type intType = stubType(TypeName.INT, primitiveHandle);

        classBuilder.addField(intType , "myIntField" );

        SourceAndReferencedTypeHandles result = classBuilder.build();

        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassFieldInt.txt");
    }

    @Test
    void addObjectField() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassFieldString"));
        ReferenceTypeHandle stringHandle = new ReferenceTypeHandle("java.lang", "String");
        Type stringType = stubType(ClassName.get("java.lang", "String"), stringHandle);

        classBuilder.addField(stringType , "myStringield" );

        SourceAndReferencedTypeHandles result = classBuilder.build();

        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassFieldString.txt");
    }



    private static Type stubType(TypeName typeName, TypeHandle typeHandle) {
        return new Type() {
            @Override
            public TypeHandle toHandle() {
                return typeHandle;
            }

            @Override
            public TypeName toJavapoet() {
                return typeName;
            }

            @Override
            public String simpleName() {
                return typeName.toString();
            }

            @Override
            public void addGenerics(List<Type> generics) {
            }

            @Override
            public void setIsArray() {
            }
        };
    }
}