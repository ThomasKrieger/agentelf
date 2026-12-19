package org.agentelf.task;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.LinkedList;
import java.util.List;

@Data
public abstract class TaskOrRunVariables {

    private String prompt;

    // see https://github.com/resilience4j/resilience4j/issues/1966
    @JsonProperty("path")
    private String modelPath;

    private List<String> includes = new LinkedList<>();

    private String target;

}
