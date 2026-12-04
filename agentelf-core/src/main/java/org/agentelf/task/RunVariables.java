package org.agentelf.task;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.tosource.ToSourceModel;
import org.agentelf.model.tosource.TypeToSource;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.yaml.TaskDescription;

import java.util.List;
import java.util.Map;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Data
public class RunVariables extends TaskOrRunVariables {

    private String llmResponse;
    private String createdClass;

    private Object model;
    private TypeToSource currentType;

    private JavaTypeRepo typeRepo;
    private ToSourceModel toSourceModel;

    private Set<ReferenceTypeHandle> processedTypes;

    // for call task
    private Map<String, TaskDescription> taskMap;

    // For Intermediate AgentelfModel processing
    private List<TypeToSource> intermediateTypeList;
}
