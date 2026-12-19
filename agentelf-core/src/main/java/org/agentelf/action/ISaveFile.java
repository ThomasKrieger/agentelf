package org.agentelf.action;

import org.agentelf.llm.outputformat.LLMOutputFormat;

import java.nio.file.Path;

public interface ISaveFile {

    void saveFile(String llmResponse, Path targetFile, LLMOutputFormat llmOutputFormat) throws Exception;

}
