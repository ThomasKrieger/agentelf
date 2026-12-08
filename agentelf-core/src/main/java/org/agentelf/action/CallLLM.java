package org.agentelf.action;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.agentelf.api.Action;
import org.agentelf.config.ConfigRepository;
import org.agentelf.config.LLMConfig;
import org.agentelf.yaml.TaskAndActionFactory;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@AllArgsConstructor
public class CallLLM {

    private final ConfigRepository configRepository;
    private final TaskAndActionFactory taskAndActionFactory;

    @Action(arguments = {"prompt"}, returnVariable = "llmResponse")
    public String callLLM(String prompt) throws InterruptedException {
        log.info("prompt: [{}]", prompt);
        LLMConfig llm = configRepository.getConfig().llm();
        return taskAndActionFactory.getLLMModelType(firstLetterToLowerCase(llm.type()))
                .call(llm.model(), prompt, llm.timeout(), llm.maxRetries());
    }

    public static String firstLetterToLowerCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

}
