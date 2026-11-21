package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.yaml.TaskAndActionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CallLLM {

    private final String type;
    private final String model;
    private final long timeout;
    private final int maxRetries;
    private final TaskAndActionFactory taskAndActionFactory;

    public CallLLM(
            @Value("${llm.type}") String type,
            @Value("${llm.model}") String model,
            @Value("${llm.timeout}") long timeout,
            @Value("${llm.maxRetries}") int maxRetries,
            TaskAndActionFactory taskAndActionFactory) {
        this.type = firstLetterToLowerCase(type);
        this.model = model;
        this.timeout = timeout;
        this.maxRetries = maxRetries;
        this.taskAndActionFactory = taskAndActionFactory;
    }

    @Action(arguments = {"prompt"}, returnVariable = "llmResponse")
    public String callLLM(String prompt) throws InterruptedException {
        return taskAndActionFactory.getLLMModelType(type).call(model, prompt, timeout, maxRetries);
    }

    public static String firstLetterToLowerCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

}
