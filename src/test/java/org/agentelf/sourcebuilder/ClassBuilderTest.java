package org.agentelf.sourcebuilder;

import org.agentelf.CompareUtil;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.type.NativeType;
import org.agentelf.type.ReferenceType;
import org.agentelf.type.Type;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.agentelf.type.NativeTypeEnum.INT;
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

        MethodBuilder bodyBuilder = classBuilder.addMethod("doWork", null, null);
        assertNotNull(bodyBuilder);

        SourceAndReferencedTypeHandles result = classBuilder.build();
        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassVoid.txt");
    }

    @Test
    void addMethodWithEmptyArgumentsAndNonReferenceReturnTypeDoesNotCollectReferencedTypes() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassInt"));
        Type intType = new NativeType(INT);

        MethodBuilder bodyBuilder = classBuilder.addMethod("getCount", Collections.emptyList(), intType);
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
        Type stringType = new ReferenceType("java.lang", "String");
        Type listType = new ReferenceType("java.util", "List");
        Type intType =  new NativeType(INT);

        List<FunctionArgument> arguments = List.of(
                FunctionArgument.builder().type(listType).name("items").build(),
                FunctionArgument.builder().type(intType).name("index").build()
        );

        MethodBuilder bodyBuilder = classBuilder.addMethod("findItem", arguments, stringType);
        assertNotNull(bodyBuilder);

        SourceAndReferencedTypeHandles result = classBuilder.build();

        assertEquals(Set.of(stringHandle, listHandle), result.referencedTypes());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassObjects.txt");
    }

    @Test
    void addIntField() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassFieldInt"));
        Type intType = new NativeType(INT);

        classBuilder.addField(intType , "myIntField" );

        SourceAndReferencedTypeHandles result = classBuilder.build();

        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassFieldInt.txt");
    }

    @Test
    void addObjectField() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassFieldString"));
        ReferenceTypeHandle stringHandle = new ReferenceTypeHandle("java.lang", "String");
        Type stringType =new ReferenceType("java.lang", "String");

        classBuilder.addField(stringType , "myStringield" );

        SourceAndReferencedTypeHandles result = classBuilder.build();

        assertEquals(Set.of(stringHandle), result.referencedTypes());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/SampleClassFieldString.txt");
    }




}