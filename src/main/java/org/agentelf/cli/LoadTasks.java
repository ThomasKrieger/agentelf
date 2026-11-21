package org.agentelf.cli;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.Resource;
import io.github.classgraph.ScanResult;
import org.agentelf.yaml.TaskDescription;
import org.agentelf.yaml.TaskParser;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class LoadTasks {

    public Map<String, TaskDescription> getYamlFilesFromClassPath() throws IOException {
        Map<String, TaskDescription> nameToTaskDescription = new HashMap<>();
        ScanResult scanResult = new ClassGraph()
                .acceptPaths("/org/agentelf/task")
                .scan();
        processFileEnding(nameToTaskDescription, scanResult, "yaml");
        processFileEnding(nameToTaskDescription, scanResult, "yml");
        return nameToTaskDescription;
    }

    private void processFileEnding(Map<String, TaskDescription> nameToTaskDescription,
                                   ScanResult scanResult,
                                   String fileEnding) throws IOException {
        for (Resource resource :
                scanResult.getResourcesWithExtension(fileEnding)) {
            try (InputStream in = resource.open()) {
                var description = new TaskParser().parse(new InputStreamReader(in));
                nameToTaskDescription.put(description.getName(), description);
            }
        }
    }
}