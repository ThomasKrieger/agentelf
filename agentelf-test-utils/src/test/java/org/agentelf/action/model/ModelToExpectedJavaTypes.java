package org.agentelf.action.model;

import org.agentelf.action.model.ExpectedJavaType;

import java.util.List;

public record ModelToExpectedJavaTypes(String modelFile, List<ExpectedJavaType> expectedJavaTypes) {
}
