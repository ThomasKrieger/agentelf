package org.agentelf.type;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClassRepoTest {

    @Test
    public void nativeType() {
        Type type = new TypeRepo().getForSimpleName("xyz", "int");
        assertEquals(NativeType.of("int"), type);
    }

}
