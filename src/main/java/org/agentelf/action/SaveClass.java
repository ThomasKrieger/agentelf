package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.file.FileOutput;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class SaveClass {

    private final Path srcTargetDir;
    private final Path testTargetDir;
    private final FileOutput fileOutput;

    public SaveClass(FileOutput fileOutput,
                     @Value("${src.main}") Path srcTargetDir,
                     @Value("${src.test}") Path testTargetDir) {
        this.fileOutput = fileOutput;
        this.srcTargetDir = srcTargetDir;
        this.testTargetDir = testTargetDir;
    }

    @Action(arguments = {"llmResponse", "packageName",  "className" , "test" })
    public void saveClass(String llmResponse, String packageName, String className, boolean test) throws Exception {
        if(test) {
            save(llmResponse,className,packageName,fileOutput, testTargetDir);
        } else {
            save(llmResponse,className,packageName,fileOutput, srcTargetDir);
        }

    }

    private void save(String llmResponse, String className, String packageName, FileOutput fileOutput, Path targetDir) throws Exception{
        Path packageDir = targetDir.resolve(packageName.replace('.', File.separatorChar));
        Files.createDirectories(packageDir);
        fileOutput.writeFile(llmResponse,className + ".java",packageDir);
    }

}
