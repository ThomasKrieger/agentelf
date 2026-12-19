package org.agentelf.llm.outputformat;

public class OutputFormatJavaClass implements LLMOutputFormat {
    @Override
    public String addToPrompt(String prompt) {
        return prompt + System.lineSeparator() + "Output exactly one compilable Java class and nothing else";
    }

    @Override
    public String toText(String llmResponse) {
        if (llmResponse == null) {
            return null;
        }
        return llmResponse.replaceAll("(?m)^```.*$", "");
    }
}
