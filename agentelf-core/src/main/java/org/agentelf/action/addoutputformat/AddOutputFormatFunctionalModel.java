package org.agentelf.action.addoutputformat;

import org.agentelf.api.Action;
import org.agentelf.llm.outputformat.LLMOutputFormat;
import org.agentelf.llm.outputformat.OutputFormatFunctionalModel;
import org.springframework.stereotype.Component;

@Component
public class AddOutputFormatFunctionalModel {

    @Action(arguments = {}, returnVariable = "llmOutputFormat")
    public LLMOutputFormat addOutputFormatFunctionalModel()  {
        return new OutputFormatFunctionalModel();
    }

}
