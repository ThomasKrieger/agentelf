package org.agentelf.llm;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

@Component
public class Gemini implements LLMModelType {

    private final String apiKey;

    public Gemini() {
        this.apiKey = System.getenv("GEMINI_API_KEY");
    }

    public String call(String modelName, String prompt,long timeout, int maxRetries) {
        GoogleAiGeminiChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .timeout(Duration.of(timeout, ChronoUnit.MILLIS))
                .maxRetries(maxRetries)
                .build();
        ChatResponse response = model.chat(ChatRequest.builder().messages(UserMessage.from(prompt)).build());
        return response.aiMessage().text();
    }

}
