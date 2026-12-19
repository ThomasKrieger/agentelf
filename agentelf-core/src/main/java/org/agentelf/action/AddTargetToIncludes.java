package org.agentelf.action;

import org.agentelf.api.Action;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.List;

@Component
public class AddTargetToIncludes {

    @Action(arguments = {"target", "includes", "prompt"}, returnVariable = "prompt")
    public String addTargetToIncludes(String target, List<String> includes, String prompt) {
        includes.add(target);
        if (prompt == null) {
            return getImplementPrompt(target);
        }
        return prompt + System.lineSeparator() + getImplementPrompt(target);
    }

    public static String getImplementPrompt(String path) {
        String fileName = Path.of(path).getFileName().toString();
        return "Implement the class " + fileName.substring(0, fileName.lastIndexOf('.'));
    }

}
