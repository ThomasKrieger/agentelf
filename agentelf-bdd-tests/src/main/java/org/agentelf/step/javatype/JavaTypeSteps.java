package org.agentelf.step.javatype;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaType;
import org.agentelf.javatype.referencetypedescription.FromClassMock;
import org.agentelf.model.function.MethodWithPrompt;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collections;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


public class JavaTypeSteps {

    private final TypeRepoScenarioContext context;

    @Autowired
    public JavaTypeSteps(TypeRepoScenarioContext context) {
        this.context = context;
    }

    @Given("FromClassMock {string} {string}")
    public void givenFromClassMock(String packageName, String className) {
        addCurrentMockToTypeRep();
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName, className);
        context.setCurrentMock(new FromClassMock(handle));
    }

    @And("implements {string} {string}")
    public void implementsType(String packageName, String interfaceName) {
        FromClassMock currentMock = context.getCurrentMock();
        assertNotNull(currentMock, "FromClassMock must be initialized before adding an implemented type");

        currentMock.addImplementedType(new ReferenceTypeHandle(packageName, interfaceName));
    }

    @When("referenceTypeRepo getAllMethodsToBeImplemented for {string} {string} is called")
    public void getAllMethodsToBeImplementedIsCalled(String packageName, String className) {
        addCurrentMockToTypeRep();
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName, className);
        Map<MethodHandle, MethodWithPrompt> result = context.getReferenceTypeRepo().getAllMethodsToBeImplemented(handle);
        context.setMethodsResult(result);
    }

    @Then("result contains exactly one method {string}")
    public void resultContainsExactlyOneMethod(String expectedMethodName) {
        Map<MethodHandle, MethodWithPrompt> result = context.getMethodsResult();
        assertNotNull(result, "Result should not be null");
        assertEquals(1, result.size(), "Expected exactly one method to be implemented");

        boolean found = result.keySet().stream()
                .anyMatch(handle -> expectedMethodName.equals(handle.name()));
        assertTrue(found, "Expected method '" + expectedMethodName + "' in result, but got: " + result.keySet());
    }

    private void addCurrentMockToTypeRep() {
        if(context.getCurrentMock() != null) {
            context.getReferenceTypeRepo().add(context.getCurrentMock());
        }
    }

    @And("has one abstract method {string} {string} without arguments")
    public void hasOneAbstractMethodWithoutArguments(String returnType, String methodName) {
        JavaType type = context.getTypeRepo().getForSimpleName("", returnType);
        MethodWithPrompt methodWithPrompt = new MethodWithPrompt(methodName,
                "testPrompt" ,"",   Collections.emptyList(),  type);
        context.getCurrentMock().addMethodToImplement(new MethodHandle(methodName, Collections.emptyList(), type.toHandle()),
                methodWithPrompt);
    }
}
