package org.agentelf.task;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public abstract class TaskOrRunVariables {

    private String prompt;
    @JsonProperty("package")
    private String packageName = "";
    @JsonProperty("class")
    private String className;

    // see https://github.com/resilience4j/resilience4j/issues/1966
    @JsonProperty("path")
    private String modelPath;

    private boolean test;

    private List<String> includes;

}
