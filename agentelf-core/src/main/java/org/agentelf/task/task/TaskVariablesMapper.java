package org.agentelf.task.task;

import org.agentelf.task.RunVariables;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TaskVariablesMapper {

    TaskVariablesMapper INSTANCE = Mappers.getMapper(TaskVariablesMapper.class);

    RunVariables toRunVariables(TaskVariables taskVariables);


}
