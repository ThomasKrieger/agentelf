package org.agentelf.taskandaction.action;

import org.agentelf.api.Action;
import org.agentelf.mustache.ApplyTemplate;
import org.agentelf.prompt.PromptType;
import org.agentelf.type.TypeRepo;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CreatePromptForClass extends CreatePromptAbstract {

    public CreatePromptForClass(ApplyTemplate applyTemplate) {
        super(applyTemplate);
    }

    @Action(arguments = {"packageName","className", "typeRepo"}, returnVariable = "prompt")
    public String createPromptForClass(String packageName,
                                          String className,
                                          TypeRepo typeRepo) throws IOException {
       return super.createPrompt(packageName,className, PromptType.CreateClass ,typeRepo.getReferenceTypeRepo());
    }

}
