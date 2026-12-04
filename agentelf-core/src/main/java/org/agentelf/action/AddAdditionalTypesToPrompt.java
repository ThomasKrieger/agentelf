package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.referencetypedescription.ReferenceTypeDescription;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@Component
public class AddAdditionalTypesToPrompt {

    @Action(arguments = {"processedTypes","typeRepo","prompt"}, returnVariable = "prompt")
    public String addAdditionalTypesToPrompt(Set<ReferenceTypeHandle> processedTypes,
                                             JavaTypeRepo typeRepo,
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
                        promptBuilder.append(referencedType.asSource());
                    }
                }
            }
        }
        promptBuilder.append(System.lineSeparator());
        promptBuilder.append(prompt);
        return promptBuilder.toString();
    }

}
