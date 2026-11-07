package org.agentelf.llm;

public interface LLMModelType {

    String call(String modelName, String prompt) throws InterruptedException;

}
