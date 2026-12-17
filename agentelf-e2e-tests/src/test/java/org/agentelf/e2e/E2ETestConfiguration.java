package org.agentelf.e2e;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = {"org.agentelf.action",
        "org.agentelf.config" ,
        "org.agentelf.file" ,
        "org.agentelf.llm" ,
        "org.agentelf.yaml",
        "org.agentelf.e2e"},
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = {
                              org.agentelf.action.SaveFile.class,
                              org.agentelf.cli.AppConfig.class
                }
        )
)
public class E2ETestConfiguration {
}
