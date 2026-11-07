package org.agentelf.llm;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class Dummy implements LLMModelType  {
    @Override
    public String call(String modelName, String prompt) throws InterruptedException {
        log.info("prompt: [{}]", prompt);
        return "DUMMY";
    }
}
