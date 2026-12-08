package org.agentelf.action;

import java.nio.file.Path;

public interface ISaveFile {

    void saveFile(String llmResponse, Path targetFile) throws Exception;

}
