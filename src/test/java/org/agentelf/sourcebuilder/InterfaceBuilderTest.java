
package org.agentelf.sourcebuilder;

import org.agentelf.CompareUtil;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.handle.TypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.type.NativeType;
import org.agentelf.type.ReferenceType;
import org.agentelf.type.Type;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.agentelf.type.NativeTypeEnum.INT;
import static org.junit.jupiter.api.Assertions.*;

class InterfaceBuilderTest {

    private InterfaceBuilder interfaceBuilder;

    @BeforeEach
    void setUp() {
        ReferenceTypeHandle targetHandle = new ReferenceTypeHandle("org.example.pkg", "MyGeneratedInterface");
        interfaceBuilder = new InterfaceBuilder(targetHandle);
    }

    @Test
    void testBuildEmptyInterface() throws IOException {
        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertNotNull(result);
        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/EmptyInterface.txt");
    }

    @Test
    void testAddAbstractMethod_EmptyArgumentsAndPrimitiveReturnType() throws IOException {
        Type primitiveReturn = new NativeType(INT);

        interfaceBuilder.addAbstractMethod("compute", Collections.emptyList(), primitiveReturn);
        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertTrue(result.referencedTypes().isEmpty());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/InterfaceIntMethod.txt");
    }

    @Test
    void testAddAbstractMethod_WithReferenceReturnType() throws IOException {
        ReferenceTypeHandle returnHandle = new ReferenceTypeHandle("java.lang", "String");
        Type refReturn = new ReferenceType("java.lang", "String");

        interfaceBuilder.addAbstractMethod("getText", null, refReturn);
        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertEquals(Set.of(returnHandle), result.referencedTypes());
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/InterfaceStringMethod.txt");
    }


    @Test
    void testAddMultipleAbstractMethods_DeduplicatesReferencedTypes() throws IOException {
        ReferenceTypeHandle sharedHandle = new ReferenceTypeHandle("org.shared", "SharedDto");
        Type sharedType = new ReferenceType("org.shared", "SharedDto");

        ReferenceTypeHandle otherHandle = new ReferenceTypeHandle("org.other", "OtherResult");
        Type otherType = new ReferenceType("org.other", "OtherResult");

        FunctionArgument arg = new FunctionArgument(sharedType, "input");

        interfaceBuilder.addAbstractMethod("methodOne", List.of(arg), sharedType);
        interfaceBuilder.addAbstractMethod("methodTwo", List.of(arg), otherType);

        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertEquals(2, result.referencedTypes().size());
        assertTrue(result.referencedTypes().contains(sharedHandle));
        assertTrue(result.referencedTypes().contains(otherHandle));
        new CompareUtil().compare(result.source(), "org/agentelf/sourcebuilder/InterfaceMultipleMethods.txt");

    }

    private static class NonRefTypeHandle implements TypeHandle {
        @Override
        public String returnValueForPrompt() {
            return "0";
        }
    }

}
