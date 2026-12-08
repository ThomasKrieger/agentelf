package org.agentelf.e2e;

import lombok.Getter;
import org.agentelf.action.ISaveFile;
import org.agentelf.api.Action;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
@Primary
public class SaveFile implements ISaveFile  {

    @Getter
    private Path targetFile;

    @Action(arguments = {"llmResponse", "targetFile"})
    public void saveFile(String llmResponse, Path targetFile) throws Exception {
        this.targetFile = targetFile;
    }

}
