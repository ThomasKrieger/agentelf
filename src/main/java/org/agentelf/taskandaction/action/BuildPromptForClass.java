package org.agentelf.taskandaction.action;

import org.agentelf.api.Action;
import org.agentelf.type.TypeRepo;
import org.springframework.stereotype.Component;

@Component
public class BuildPromptForClass {


    @Action(arguments = {"packageName",  "className" , "typeRepo" }, returnVariable = "prompt")
    public String buildPromptForClass(String packageName,
                                      String className,
                                      TypeRepo typeRepo) throws Exception {
       return null;
    }

}
