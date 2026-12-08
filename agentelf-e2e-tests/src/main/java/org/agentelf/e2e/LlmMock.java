package org.agentelf.e2e;

import lombok.Getter;
import org.agentelf.llm.LLMModelType;
import org.springframework.stereotype.Component;

@Component
public class LlmMock implements LLMModelType {

    @Getter
    private String prompt;

    @Override
    public String call(String modelName,
                       String prompt,
                       long timeout,
                       int maxRetries) throws InterruptedException {
        this.prompt = prompt;
        return """
                public class ParseableClass {
                
                }
                """;
    }
}
