package org.agentelf.prompt;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.agentelf.type.ReferenceTypeRepo;

@AllArgsConstructor
public class ProcessPrompt {

    @Getter
    private final PromptType promptType;
    private final ReferenceTypeRepo referenceTypeRepo;

    /**
     * parses the prompt using regexp
     * if promptType == CreateClass remove what inside '''test  ... '''
     * if promptType == CreateTest  remove what inside '''prompt  ...'''
     * if promptType == None  remove both tags
     */
    public String removeTags() {
        return null;
    }

    /**
     * for each @text check if this is a path e.g. contains /   If yes
     * checks if it is fully qualified path. If yes loads the file from the file system
     * if not loads the file from the working directory
     * and add the text to the prompt
     * <p>
     * If it is not a path, separate the text into packsge name, classname and checks if it
     * can be loaded from referenceTypeRepo using getModelOrSource
     * if yes add the text from asSource to the prompt
     * if no try to load it from the working dir
     *
     */
    public String resolveAt(String prompt) {
        return null;
    }

}
