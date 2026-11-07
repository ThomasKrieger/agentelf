package org.agentelf.taskandaction.action;

import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.prompt.ProcessPrompt;
import org.agentelf.prompt.PromptType;
import org.agentelf.type.TypeRepo;
import org.agentelf.type.referencetypedescription.ReferenceTypeDescription;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AddAdditionalTypesToPrompt {

    @Action(arguments = {"packageName","className", "typeRepo","prompt"}, returnVariable = "prompt")
    public String addAdditionalTypesToPrompt(String packageName,
                                       String className,
                                       TypeRepo typeRepo,
                                       String prompt) throws IOException {
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,className);
        ReferenceTypeDescription type = typeRepo.getReferenceTypeRepo().getModelOrSource(handle);
        StringBuilder promptBuilder = new StringBuilder();
        for(ReferenceTypeHandle referenced : type.getReferencedClasses()) {
            ReferenceTypeDescription referencedType = typeRepo.getReferenceTypeRepo().getModelOrSource(referenced);
            if(referencedType != null) {
                promptBuilder.append(referencedType.asSourceOrWithPrompt(new ProcessPrompt(PromptType.None,
                        typeRepo.getReferenceTypeRepo())));
            }
        }
        promptBuilder.append(System.lineSeparator());
        promptBuilder.append(prompt);
        return promptBuilder.toString();
    }

}
