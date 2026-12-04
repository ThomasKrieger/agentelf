package org.agentelf.sourcebuilder;

import com.palantir.javapoet.MethodSpec;

public class MethodBodyBuilder {

    private final MethodSpec.Builder builder;

    public MethodBodyBuilder(MethodSpec.Builder builder) {
        this.builder = builder;
    }

    public MethodBodyBuilder addStatement(String format, Object... args) {
        builder.addStatement(format, args);
        return this;
    }

}