package org.agentelf.step.javatype;

import io.cucumber.spring.ScenarioScope;
import lombok.Getter;
import lombok.Setter;
import org.agentelf.handle.MethodHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.javatype.referencetypedescription.FromClassMock;
import org.agentelf.model.function.MethodWithPrompt;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ScenarioScope
@Getter
@Setter
public class TypeRepoScenarioContext {

    private final JavaTypeRepo typeRepo = new JavaTypeRepo();
    private final ReferenceTypeRepo referenceTypeRepo = typeRepo.getReferenceTypeRepo();
    private FromClassMock currentMock;
    private Map<MethodHandle, MethodWithPrompt> methodsResult;

}
