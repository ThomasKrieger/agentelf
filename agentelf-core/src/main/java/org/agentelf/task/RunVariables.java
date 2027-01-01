package org.agentelf.task;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.llm.outputformat.LLMOutputFormat;
import org.agentelf.target.source.TargetSourceModel;
import org.agentelf.target.source.TargetSourceType;
import org.agentelf.yaml.TaskDescription;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Data
public class RunVariables extends TaskOrRunVariables {

    private String llmResponse;
    private String createdClass;

    private Object model;

    private JavaTypeRepo typeRepo;
    private TargetSourceModel targetSourceModel;

    private Set<ReferenceTypeHandle> processedTypes;

    // for call task
    private Map<String, TaskDescription> taskMap;

    // For Intermediate AgentelfModel processing
    private List<TargetSourceType> intermediateTypeList;

    private LLMOutputFormat llmOutputFormat;

    private Path targetFile;

}
