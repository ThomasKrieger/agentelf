package org.agentelf.config;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LLMConfig(String type,
                        String model,
                        long timeout,
                        @JsonProperty("max-retries") int maxRetries) {
}
