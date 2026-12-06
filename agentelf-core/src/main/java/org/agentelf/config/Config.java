package org.agentelf.config;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record Config(@JsonProperty("context-dir") String contextDir,
                     List<String> projects,
                     LLMConfig llm) {
}
