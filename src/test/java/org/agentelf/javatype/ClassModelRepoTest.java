package org.agentelf.javatype;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClassModelRepoTest {

    @Test
    public void nativeType() {
        JavaType type = new JavaTypeRepo().getForSimpleName("xyz", "int");
        assertEquals(NativeType.of("int"), type);
    }

}
