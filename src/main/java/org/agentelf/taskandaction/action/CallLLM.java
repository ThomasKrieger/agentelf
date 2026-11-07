package org.agentelf.taskandaction.action;

import org.agentelf.api.Action;
import org.agentelf.yaml.TaskAndActionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CallLLM {

    private final String type;
    private final String model;
    private final TaskAndActionFactory taskAndActionFactory;

    public CallLLM(
            @Value("${llm.type}") String type,
            @Value("${llm.model}") String model,
            TaskAndActionFactory taskAndActionFactory) {
        this.type = firstLetterToLowerCase(type);
        this.model = model;
        this.taskAndActionFactory = taskAndActionFactory;
    }

    @Action(arguments = {"prompt"}, returnVariable = "llmResponse")
    public String callLLM(String prompt) throws InterruptedException {
        return  taskAndActionFactory.getLLMModelType(type).call(model,prompt);
    }

    public static String firstLetterToLowerCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

}
