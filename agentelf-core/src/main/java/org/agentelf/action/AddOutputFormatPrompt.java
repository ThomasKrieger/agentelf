package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.llm.outputformat.LLMOutputFormat;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AddOutputFormatPrompt {

    @Action(arguments = {"llmOutputFormat", "prompt"}, returnVariable = "prompt")
    public String addOutputFormatPrompt(LLMOutputFormat llmOutputFormat , String prompt) throws IOException {
        return llmOutputFormat.addToPrompt(prompt);
    }

}
