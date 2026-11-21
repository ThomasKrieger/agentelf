package org.agentelf.action;


import lombok.RequiredArgsConstructor;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.mustache.ApplyTemplate;
import org.agentelf.prompt.ProcessPrompt;
import org.agentelf.prompt.PromptType;
import org.agentelf.type.ReferenceTypeRepo;
import org.agentelf.type.referencetypedescription.ReferenceTypeDescription;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
public abstract class CreatePromptAbstract {

    private final ApplyTemplate applyTemplate;

    protected String createPrompt(String packageName,
                                  String className,
                                  String prompt,
                                  PromptType promptType,
                                  ReferenceTypeRepo referenceTypeRepo) throws IOException {
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,className);
        ReferenceTypeDescription description = referenceTypeRepo.getModelOrSource(handle);
         prompt = prompt  + System.lineSeparator() + description.asSourceOrWithPrompt(new ProcessPrompt(promptType,referenceTypeRepo));
        return  prompt + System.lineSeparator() + createInitialPrompt(packageName,className,promptType) + System.lineSeparator();
    }

    private String createInitialPrompt(String packageName,String className, PromptType promptType) throws IOException {
        String templateName =
         switch (promptType) {
            case CreateClass -> "promptCreateClass.mustache";
            case CreateTest -> "promptUnitTest.mustache";
            case None -> {
                throw new RuntimeException("not valid");
            }
        };
        Map<String,Object> context = new HashMap<>();
        context.put("packageName",packageName);
        context.put("name",className);
        return applyTemplate.apply(context,templateName);
    }

}
