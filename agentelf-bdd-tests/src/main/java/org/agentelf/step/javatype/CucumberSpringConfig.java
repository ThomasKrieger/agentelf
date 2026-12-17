package org.agentelf.step.javatype;


import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.ContextConfiguration;

@CucumberContextConfiguration
@ContextConfiguration(classes = CucumberSpringConfig.TestConfig.class)
public class CucumberSpringConfig {

    @Configuration
    @ComponentScan(basePackages = "org.agentelf")
    public static class TestConfig {
    }
}
