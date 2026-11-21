package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.mustache.ApplyTemplate;
import org.agentelf.prompt.PromptType;
import org.agentelf.type.TypeRepo;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CreatePromptForUnitTest extends CreatePromptAbstract {


    public CreatePromptForUnitTest(ApplyTemplate applyTemplate) {
        super(applyTemplate);
    }

    @Action(arguments = {"packageName","className", "prompt" , "typeRepo"}, returnVariable = "prompt")
    public String createPromptForClass(String packageName,
                                       String className,
                                       String prompt,
                                       TypeRepo typeRepo) throws IOException {
        return super.createPrompt(packageName,className, prompt, PromptType.CreateTest ,typeRepo.getReferenceTypeRepo());
    }

}
