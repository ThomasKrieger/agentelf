package org.agentelf.model.source;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.model.type.ClassModel;
import org.agentelf.model.type.InterfaceModel;
import org.agentelf.model.type.VariationModel;

import java.util.List;

public record SourceModel(@JsonProperty("package") String packageName,
                          String target,
                          List<InterfaceModel> interfaces,
                          List<ClassModel> classes,
                          List<VariationModel> variations) {
}
