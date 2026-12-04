package org.agentelf.llm;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
public class Dummy implements LLMModelType  {
    @Override
    public String call(String modelName, String prompt,long timeout, int maxRetries) throws InterruptedException {

        throw new RuntimeException("processing stopped");
    }
}
