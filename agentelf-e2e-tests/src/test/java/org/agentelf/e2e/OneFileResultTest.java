package org.agentelf.e2e;

import org.agentelf.cli.AgentElf;
import org.agentelf.yaml.TaskAndActionFactorySpring;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.agentelf.NormalizeUtil.normalize;
import static org.agentelf.NormalizeUtil.normalizeFromResources;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OneFileResultTest {

    @ParameterizedTest
    @MethodSource("cases")
    void oneFileResult(OneFileResultTestCase testCase) throws IOException {
        TaskAndActionFactorySpring beanFactory = new AgentElf().processTask(
                testCase.task(),
                E2ETestConfiguration.class);
        LlmMock llmMock = (LlmMock) beanFactory.getBeanFactory().getBean("llmMock");
        SaveFile saveFile = (SaveFile) beanFactory.getBeanFactory().getBean("saveFile");
        assertEquals(Path.of(testCase.path()) , saveFile.getTargetFile());
        assertEquals(normalize(llmMock.getPrompt()), normalizeFromResources(this.getClass(),testCase.expectedPromptFile()));
    }

    public static Stream<OneFileResultTestCase> cases() {
        return Stream.of(
                new OneFileResultTestCase("promptToClass.yml" ,
                        "src/test/java/org/agentelf/e2e/LlmMockTest.java",
                        "promptToClass.txt"),
                new OneFileResultTestCase("typeModelToSource.yml" ,
                        "src/main/java/org/agentelf/sourcebuilder/MethodBuilder.java",
                        "typeModelToSource.txt"),
                new OneFileResultTestCase("promptToTypeModel.yml" ,
                        "src/main/model/functional/ModelElement.yaml",
                        "promptToTypeModel.txt"),
                new OneFileResultTestCase("implementClass.yml" ,
                        "src/main/java/org/agentelf/guineapig/ConcreteClass.java",
                        "implementClass.txt"));
    }

}
