package org.agentelf.sourcebuilder;

import org.agentelf.CompareUtil;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaType;
import org.agentelf.javatype.NativeType;
import org.agentelf.javatype.ReferenceType;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.sourcebuilder.ClassBuilder;
import org.agentelf.sourcebuilder.MethodBuilder;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.agentelf.javatype.NativeTypeEnum.INT;
import static org.junit.jupiter.api.Assertions.*;

class ClassModelBuilderTest {

    @Test
    void buildWithNoMethodsReturnsEmptyClassAndNoReferencedTypes() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("empty" , "EmptyClass"));
        String result = classBuilder.build();
        assertTrue(classBuilder.getReferencedTypes().isEmpty());
        new CompareUtil().compare(result, this.getClass(), "EmptyClass.txt");
    }

    @Test
    void addMethodWithNullArgumentsAndNullReturnTypeDefaultsToVoidAndNoParameters() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassVoid"));

        MethodBuilder bodyBuilder = classBuilder.addMethod("doWork", null, null);
        assertNotNull(bodyBuilder);

        String result = classBuilder.build();
        assertTrue(classBuilder.getReferencedTypes().isEmpty());
        new CompareUtil().compare(result, this.getClass(), "SampleClassVoid.txt");
    }

    @Test
    void addMethodWithEmptyArgumentsAndNonReferenceReturnTypeDoesNotCollectReferencedTypes() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassInt"));
        JavaType intType = new NativeType(INT);

        MethodBuilder bodyBuilder = classBuilder.addMethod("getCount", Collections.emptyList(), intType);
        assertNotNull(bodyBuilder);

        String result = classBuilder.build();

        assertTrue(classBuilder.getReferencedTypes().isEmpty());
        new CompareUtil().compare(result, this.getClass(), "SampleClassInt.txt");
    }

    @Test
    void addMethodWithReferenceReturnTypeAndMixedArgumentsCollectsOnlyReferenceTypes() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassObjects"));
        ReferenceTypeHandle stringHandle = new ReferenceTypeHandle("java.lang", "String");
        ReferenceTypeHandle listHandle = new ReferenceTypeHandle("java.util", "List");
        JavaType stringType = new ReferenceType("java.lang", "String");
        JavaType listType = new ReferenceType("java.util", "List");
        JavaType intType =  new NativeType(INT);

        List<FunctionArgument> arguments = List.of(
                FunctionArgument.builder().type(listType).name("items").build(),
                FunctionArgument.builder().type(intType).name("index").build()
        );

        MethodBuilder bodyBuilder = classBuilder.addMethod("findItem", arguments, stringType);
        assertNotNull(bodyBuilder);

        String result = classBuilder.build();

        assertEquals(Set.of(stringHandle, listHandle), classBuilder.getReferencedTypes());
        new CompareUtil().compare(result, this.getClass(), "SampleClassObjects.txt");
    }

    @Test
    void addIntField() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassFieldInt"));
        JavaType intType = new NativeType(INT);

        classBuilder.addField(intType , "myIntField" );

        String result = classBuilder.build();

        assertTrue(classBuilder.getReferencedTypes().isEmpty());
        new CompareUtil().compare(result, this.getClass(), "SampleClassFieldInt.txt");
    }

    @Test
    void addObjectField() throws IOException {
        ClassBuilder classBuilder = new ClassBuilder(new ReferenceTypeHandle("sample" , "SampleClassFieldString"));
        ReferenceTypeHandle stringHandle = new ReferenceTypeHandle("java.lang", "String");
        JavaType stringType =new ReferenceType("java.lang", "String");

        classBuilder.addField(stringType , "myStringield" );

        String result = classBuilder.build();

        assertEquals(Set.of(stringHandle), classBuilder.getReferencedTypes());
        new CompareUtil().compare(result, this.getClass(), "SampleClassFieldString.txt");
    }




}