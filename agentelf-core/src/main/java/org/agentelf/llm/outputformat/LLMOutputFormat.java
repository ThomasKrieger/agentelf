package org.agentelf.llm.outputformat;

import java.io.IOException;

public interface LLMOutputFormat {

    String addToPrompt(String prompt) throws IOException;
    String toText(String llmResponse) throws IOException;

}
