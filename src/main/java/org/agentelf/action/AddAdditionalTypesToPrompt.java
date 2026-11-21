package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.prompt.ProcessPrompt;
import org.agentelf.prompt.PromptType;
import org.agentelf.type.TypeRepo;
import org.agentelf.type.referencetypedescription.ReferenceTypeDescription;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@Component
public class AddAdditionalTypesToPrompt {

    @Action(arguments = {"processedTypes","typeRepo","prompt"}, returnVariable = "prompt")
    public String addAdditionalTypesToPrompt(Set<ReferenceTypeHandle> processedTypes,
                                             TypeRepo typeRepo,
                                             String prompt) throws IOException {
        StringBuilder promptBuilder = new StringBuilder();
        Set<ReferenceTypeHandle> alreadyAdded = new HashSet<>(processedTypes);
        for (ReferenceTypeHandle handle : processedTypes) {
            ReferenceTypeDescription type = typeRepo.getReferenceTypeRepo().getModelOrSource(handle);
            for (ReferenceTypeHandle referenced : type.getReferencedClasses()) {
                if (!alreadyAdded.contains(referenced)) {
                    alreadyAdded.add(referenced);
                    ReferenceTypeDescription referencedType = typeRepo.getReferenceTypeRepo().getModelOrSource(referenced);
                    if (referencedType != null) {
                        promptBuilder.append(referencedType.asSourceOrWithPrompt(new ProcessPrompt(PromptType.None,
                                typeRepo.getReferenceTypeRepo())));
                    }
                }
            }
        }
        promptBuilder.append(System.lineSeparator());
        promptBuilder.append(prompt);
        return promptBuilder.toString();
    }

}
