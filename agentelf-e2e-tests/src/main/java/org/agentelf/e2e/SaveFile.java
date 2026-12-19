package org.agentelf.e2e;

import lombok.Getter;
import org.agentelf.action.ISaveFile;
import org.agentelf.api.Action;
import org.agentelf.llm.outputformat.LLMOutputFormat;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
@Primary
public class SaveFile implements ISaveFile  {

    @Getter
    private Path targetFile;

    @Action(arguments = {"llmResponse", "targetFile" , "llmOutputFormat"})
    public void saveFile(String llmResponse, Path targetFile, LLMOutputFormat llmOutputFormat) throws Exception {
        this.targetFile = targetFile;
    }

}
