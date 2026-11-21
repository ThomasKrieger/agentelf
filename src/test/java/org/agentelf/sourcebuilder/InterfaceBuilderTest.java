
package org.agentelf.sourcebuilder;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeName;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.handle.TypeHandle;
import org.agentelf.model.function.FunctionArgument;
import org.agentelf.type.Type;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class InterfaceBuilderTest {

    private ReferenceTypeHandle targetHandle;
    private InterfaceBuilder interfaceBuilder;

    @BeforeEach
    void setUp() {
        targetHandle = new ReferenceTypeHandle("org.example.pkg", "MyGeneratedClass");
        interfaceBuilder = new InterfaceBuilder(targetHandle);
    }

    @Test
    void testBuildEmptyClass() {
        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertNotNull(result);
        assertTrue(result.referencedTypes().isEmpty());
        String expectedSource = """
                package org.example.pkg;

                public class MyGeneratedClass {
                }
                """;
        assertEquals(normalizeLineEndings(expectedSource), normalizeLineEndings(result.source()));
    }

    @Test
    void testAddAbstractMethod_NullArgumentsAndNullReturnType() {
        interfaceBuilder.addAbstractMethod("doSomething", null, null);
        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertTrue(result.referencedTypes().isEmpty());
        assertTrue(result.source().contains("public abstract void doSomething();"));
    }

    @Test
    void testAddAbstractMethod_EmptyArgumentsAndPrimitiveReturnType() {
        Type primitiveReturn = new StubType(new NonRefTypeHandle(), TypeName.INT);

        interfaceBuilder.addAbstractMethod("compute", Collections.emptyList(), primitiveReturn);
        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertTrue(result.referencedTypes().isEmpty());
        assertTrue(result.source().contains("public abstract int compute();"));
    }

    @Test
    void testAddAbstractMethod_WithReferenceReturnType() {
        ReferenceTypeHandle returnHandle = new ReferenceTypeHandle("java.lang", "String");
        Type refReturn = new StubType(returnHandle, ClassName.get("java.lang", "String"));

        interfaceBuilder.addAbstractMethod("getText", null, refReturn);
        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertEquals(Set.of(returnHandle), result.referencedTypes());
        assertTrue(result.source().contains("public abstract String getText();"));
    }

    @Test
    void testAddAbstractMethod_WithVariousArguments() {
        ReferenceTypeHandle arg1Handle = new ReferenceTypeHandle("org.custom", "CustomArg");
        Type arg1Type = new StubType(arg1Handle, ClassName.get("org.custom", "CustomArg"));
        FunctionArgument arg1 = new FunctionArgument(arg1Type, "firstArg");

        Type arg2Type = new StubType(new NonRefTypeHandle(), TypeName.BOOLEAN);
        FunctionArgument arg2 = new FunctionArgument(arg2Type, "secondArg");

        // Edge case: FunctionArgument with null Type, overridden addToBuilder to avoid NPE
        FunctionArgument arg3WithNullType = new FunctionArgument(null, "thirdArg") {
            @Override
            public void addToBuilder(MethodSpec.Builder builder) {
                builder.addParameter(TypeName.DOUBLE, name());
            }
        };

        List<FunctionArgument> args = List.of(arg1, arg2, arg3WithNullType);
        interfaceBuilder.addAbstractMethod("process", args, null);

        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertEquals(1, result.referencedTypes().size());
        assertTrue(result.referencedTypes().contains(arg1Handle));
        assertTrue(result.source().contains("import org.custom.CustomArg;"));
        assertTrue(result.source().contains("public abstract void process(CustomArg firstArg, boolean secondArg, double thirdArg);"));
    }

    @Test
    void testAddMultipleAbstractMethods_DeduplicatesReferencedTypes() {
        ReferenceTypeHandle sharedHandle = new ReferenceTypeHandle("org.shared", "SharedDto");
        Type sharedType = new StubType(sharedHandle, ClassName.get("org.shared", "SharedDto"));

        ReferenceTypeHandle otherHandle = new ReferenceTypeHandle("org.other", "OtherResult");
        Type otherType = new StubType(otherHandle, ClassName.get("org.other", "OtherResult"));

        FunctionArgument arg = new FunctionArgument(sharedType, "input");

        interfaceBuilder.addAbstractMethod("methodOne", List.of(arg), sharedType);
        interfaceBuilder.addAbstractMethod("methodTwo", List.of(arg), otherType);

        SourceAndReferencedTypeHandles result = interfaceBuilder.build();

        assertEquals(2, result.referencedTypes().size());
        assertTrue(result.referencedTypes().contains(sharedHandle));
        assertTrue(result.referencedTypes().contains(otherHandle));
        assertTrue(result.source().contains("public abstract SharedDto methodOne(SharedDto input);"));
        assertTrue(result.source().contains("public abstract OtherResult methodTwo(SharedDto input);"));
    }

    private String normalizeLineEndings(String text) {
        return text.replace("\r\n", "\n").trim();
    }

    private static class NonRefTypeHandle implements TypeHandle {
        @Override
        public String returnValueForPrompt() {
            return "0";
        }
    }

    private static class StubType implements Type {
        private final TypeHandle handle;
        private final TypeName typeName;

        StubType(TypeHandle handle, TypeName typeName) {
            this.handle = handle;
            this.typeName = typeName;
        }

        @Override
        public TypeHandle toHandle() {
            return handle;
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
    }
}
