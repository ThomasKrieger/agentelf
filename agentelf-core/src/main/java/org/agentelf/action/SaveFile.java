package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.file.FileOutput;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class SaveFile implements ISaveFile {

    private final FileOutput fileOutput;

    public SaveFile(FileOutput fileOutput) {
        this.fileOutput = fileOutput;
    }

    @Action(arguments = {"llmResponse", "targetFile"})
    public void saveFile(String llmResponse, Path targetFile) throws Exception {
        Path directory = targetFile.getParent();
        Path fileName = targetFile.getFileName();
        Files.createDirectories(directory);
        fileOutput.writeFile(llmResponse,fileName.toString(),directory);
    }

    public static Path createTargetFilePath(String rootDir, String packageName, String className) {
        Path packageDir = Path.of(rootDir).resolve(packageName.replace('.', File.separatorChar));
        return  packageDir.resolve(className + ".java");
    }


}
