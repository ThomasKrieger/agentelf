package org.agentelf.cli;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"org.agentelf.action",
        "org.agentelf.config" ,
        "org.agentelf.file" ,
        "org.agentelf.llm" ,
        "org.agentelf.yaml"})
public class AppConfig  {

}
