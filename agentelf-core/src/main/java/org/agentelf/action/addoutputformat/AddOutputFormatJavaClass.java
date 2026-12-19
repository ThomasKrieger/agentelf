package org.agentelf.action.addoutputformat;

import org.agentelf.api.Action;
import org.agentelf.llm.outputformat.LLMOutputFormat;
import org.agentelf.llm.outputformat.OutputFormatJavaClass;
import org.springframework.stereotype.Component;

@Component
public class AddOutputFormatJavaClass {

    @Action(arguments = {}, returnVariable = "llmOutputFormat")
    public LLMOutputFormat addOutputFormatJavaClass()  {
        return new OutputFormatJavaClass();
    }

}
