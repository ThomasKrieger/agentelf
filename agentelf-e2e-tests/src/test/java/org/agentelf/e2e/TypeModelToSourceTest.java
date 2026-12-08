package org.agentelf.e2e;

import org.agentelf.CompareUtil;
import org.agentelf.cli.AgentElf;
import org.agentelf.yaml.TaskAndActionFactorySpring;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TypeModelToSourceTest {

    @Test
    void typeModelToSource() throws IOException {
        TaskAndActionFactorySpring beanFactory = new AgentElf().processTask(
                "typeModelToSource.yml",
                E2ETestConfiguration.class);
        LlmMock llmMock = (LlmMock) beanFactory.getBeanFactory().getBean("llmMock");
        SaveFile saveFile = (SaveFile) beanFactory.getBeanFactory().getBean("saveFile");
        assertEquals(Path.of("src/main/java/org/agentelf/sourcebuilder/MethodBuilder.java") , saveFile.getTargetFile());
        new CompareUtil().compare(llmMock.getPrompt(),this.getClass(),"TypeModelToSourcePrompt.txt");
    }

}
