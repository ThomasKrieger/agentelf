
package org.agentelf.sourcebuilder;

import org.agentelf.CompareUtil;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.handle.TypeHandle;
import org.agentelf.javatype.JavaType;
import org.agentelf.javatype.NativeType;
import org.agentelf.javatype.ReferenceType;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.sourcebuilder.InterfaceBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.agentelf.javatype.NativeTypeEnum.INT;
import static org.junit.jupiter.api.Assertions.*;

class InterfaceModelBuilderTest {

    private InterfaceBuilder interfaceBuilder;

    @BeforeEach
    void setUp() {
        ReferenceTypeHandle targetHandle = new ReferenceTypeHandle("org.example.pkg", "MyGeneratedInterface");
        interfaceBuilder = new InterfaceBuilder(targetHandle);
    }

    @Test
    void testBuildEmptyInterface() throws IOException {
        String result = interfaceBuilder.build();

        assertNotNull(result);
        assertTrue(interfaceBuilder.getReferencedTypes().isEmpty());
        new CompareUtil().compare(result, this.getClass(), "EmptyInterface.txt");
    }

    @Test
    void testAddAbstractMethod_EmptyArgumentsAndPrimitiveReturnType() throws IOException {
        JavaType primitiveReturn = new NativeType(INT);

        interfaceBuilder.addAbstractMethod("compute", Collections.emptyList(), primitiveReturn);
        String result = interfaceBuilder.build();

        assertTrue(interfaceBuilder.getReferencedTypes().isEmpty());
        new CompareUtil().compare(result, this.getClass(), "InterfaceIntMethod.txt");
    }

    @Test
    void testAddAbstractMethod_WithReferenceReturnType() throws IOException {
        ReferenceTypeHandle returnHandle = new ReferenceTypeHandle("java.lang", "String");
        JavaType refReturn = new ReferenceType("java.lang", "String");

        interfaceBuilder.addAbstractMethod("getText", null, refReturn);
        String result = interfaceBuilder.build();

        assertEquals(Set.of(returnHandle), interfaceBuilder.getReferencedTypes());
        new CompareUtil().compare(result, this.getClass(), "InterfaceStringMethod.txt");
    }


    @Test
    void testAddMultipleAbstractMethods_DeduplicatesReferencedTypes() throws IOException {
        ReferenceTypeHandle sharedHandle = new ReferenceTypeHandle("org.shared", "SharedDto");
        JavaType sharedType = new ReferenceType("org.shared", "SharedDto");

        ReferenceTypeHandle otherHandle = new ReferenceTypeHandle("org.other", "OtherResult");
        JavaType otherType = new ReferenceType("org.other", "OtherResult");

        FunctionArgument arg = new FunctionArgument(sharedType, "input");

        interfaceBuilder.addAbstractMethod("methodOne", List.of(arg), sharedType);
        interfaceBuilder.addAbstractMethod("methodTwo", List.of(arg), otherType);

        String result = interfaceBuilder.build();

        assertEquals(2, interfaceBuilder.getReferencedTypes().size());
        assertTrue(interfaceBuilder.getReferencedTypes().contains(sharedHandle));
        assertTrue(interfaceBuilder.getReferencedTypes().contains(otherHandle));
        new CompareUtil().compare(result, this.getClass(), "InterfaceMultipleMethods.txt");

    }

    private static class NonRefTypeHandle implements TypeHandle {
        @Override
        public String returnValueForPrompt() {
            return "0";
        }
    }

}
