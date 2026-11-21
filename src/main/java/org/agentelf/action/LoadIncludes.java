package org.agentelf.action;

import org.agentelf.api.Action;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


@Component
public class LoadIncludes {

    @Action(arguments = {"prompt", "includes"},
            returnVariable = "prompt")
    public String loadIncludes(String prompt, List<String> includes) throws Exception {
        StringBuilder result = new StringBuilder(prompt);
        if (includes != null) {
            for (String include : includes) {
                result.append(System.lineSeparator());
                try (InputStream inputStream = Files.newInputStream(Path.of(include))) {
                    result.append(new String(inputStream.readAllBytes(), StandardCharsets.UTF_8));
                }
            }
        }
        return result.toString();
    }

}