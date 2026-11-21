package org.agentelf.llm;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Map;

@Component
public class Ollama implements LLMModelType {

    private final String BASE_URL = "https://ollama.com";
    private final String apiKey;

    public Ollama() {
        this.apiKey = System.getenv("OLLAMA_API_KEY");
    }
    @Override
    public String call(String modelName, String prompt,long timeout,int maxRetries) throws InterruptedException {
        ChatModel model = OllamaChatModel.builder()
                .baseUrl(BASE_URL)
                .modelName(modelName)
                .maxRetries(maxRetries)
                .timeout(Duration.of(timeout, ChronoUnit.MILLIS))
                .customHeaders(Map.of(
                        "Authorization", "Bearer " + apiKey
                ))
                .build();
        return model.chat(prompt);
    }
}
