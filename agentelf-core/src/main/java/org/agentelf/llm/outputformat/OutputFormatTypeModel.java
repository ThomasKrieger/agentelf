package org.agentelf.llm.outputformat;

import org.agentelf.model.typemodel.TypeModel;

import java.io.IOException;

import static org.agentelf.llm.outputformat.OutputFormatFunctionalModel.fromJsonToYaml;

public class OutputFormatTypeModel implements LLMOutputFormat  {

    @Override
    public String addToPrompt(String prompt) throws IOException {
        return OutputFormatFunctionalModel.addToPrompt(prompt,"TypeModel.json");
    }

    @Override
    public String toText(String llmResponse) throws IOException {
        return fromJsonToYaml(llmResponse, TypeModel.class);
    }

}
