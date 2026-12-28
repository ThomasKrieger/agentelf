package org.agentelf.action.addoutputformat;

import org.agentelf.api.Action;
import org.agentelf.llm.outputformat.LLMOutputFormat;
import org.agentelf.llm.outputformat.OutputFormatSourceModel;
import org.springframework.stereotype.Component;

@Component
public class AddOutputFormatTypeModel {

    @Action(arguments = {}, returnVariable = "llmOutputFormat")
    public LLMOutputFormat addOutputFormatTypeModel()  {
        return new OutputFormatSourceModel();
    }

}
