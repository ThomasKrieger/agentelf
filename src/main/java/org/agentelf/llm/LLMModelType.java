package org.agentelf.llm;

public interface LLMModelType {

    String call(String modelName, String prompt, long timeout, int maxRetries) throws InterruptedException;

}
