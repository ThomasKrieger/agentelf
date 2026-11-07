package org.agentelf.graph;

import lombok.Getter;
import org.agentelf.handle.MethodHandle;
import org.agentelf.model.function.MethodWithPrompt;

import java.util.HashMap;
import java.util.Map;

public class MethodsToBeImplemented {

    @Getter
    private final Map<MethodHandle, MethodWithPrompt> methodHandleToPrompt = new HashMap<>();

    public void add(MethodHandle methodHandle , MethodWithPrompt prompt) {
        methodHandleToPrompt.put(methodHandle,prompt);
    }


}
