package org.agentelf.llm;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.googleai.BatchRequestResponse;
import dev.langchain4j.model.googleai.GoogleAiGeminiBatchChatModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Slf4j
public class GeminiBatch implements LLMModelType {

    private final String apiKey;

    public GeminiBatch() {
        this.apiKey = System.getenv("GEMINI_API_KEY");
    }

    @Override
    public String call(String modelName, String prompt,long timeout,int maxRetries) throws InterruptedException {
        GoogleAiGeminiBatchChatModel model =
                GoogleAiGeminiBatchChatModel.builder()
                        .apiKey(apiKey)
                        .modelName(modelName)
                        .build();
        List<String> prompts = Collections.singletonList(prompt);
        List<ChatRequest> requests = prompts.stream()
                .map(one -> ChatRequest.builder()
                        .messages(UserMessage.from(one))
                        .build())
                .toList();
        BatchRequestResponse.BatchResponse<ChatResponse> response = model.createBatchInline("agentelf", 0L, requests);

        while (true) {
            switch (response) {
                case BatchRequestResponse.BatchIncomplete<ChatResponse> incomplete -> {
                    Thread.sleep(30 * 1000);
                    response = model.retrieveBatchResults(incomplete.batchName());
                    log.info("waiting for response");
                }
                case BatchRequestResponse.BatchSuccess<ChatResponse> success -> {
                    if (success.errors() != null && !success.errors().isEmpty()) {
                        throw new RuntimeException(
                                "Batch completed with errors: " + success.errors());
                    }
                    return success.responses().stream()
                            .map(one -> one.aiMessage().text())
                            .collect(Collectors.joining());
                }
                case BatchRequestResponse.BatchError<ChatResponse> error -> {
                    throw new RuntimeException(
                            "Batch failed: " + error.code() + " - " + error.message());
                }
            }
        }

    }
}
