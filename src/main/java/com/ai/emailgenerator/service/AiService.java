package com.ai.emailgenerator.service;

import com.ai.emailgenerator.exception.AiServiceException;
import tools.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Map;

@Service
public class AiService {

    private final WebClient webClient;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    public AiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public String generateReply(String prompt) {

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of(
                                "parts", List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );

        try {

            JsonNode response = webClient.post()
                    .uri(geminiApiUrl + "?key=" + geminiApiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            // Gemini did not return a response
            if (response == null) {
                throw new AiServiceException(
                        "No response received from Gemini AI",
                        HttpStatus.BAD_GATEWAY
                );
            }

            JsonNode candidates = response.path("candidates");

            // Gemini response does not contain candidates
            if (!candidates.isArray() || candidates.isEmpty()) {
                throw new AiServiceException(
                        "Gemini AI did not return any candidate response",
                        HttpStatus.BAD_GATEWAY
                );
            }

            JsonNode firstCandidate = candidates.get(0);

            JsonNode parts = firstCandidate
                    .path("content")
                    .path("parts");

            // Gemini response does not contain generated text
            if (!parts.isArray() || parts.isEmpty()) {
                throw new AiServiceException(
                        "Gemini AI response does not contain generated text",
                        HttpStatus.BAD_GATEWAY
                );
            }

            JsonNode textNode = parts.get(0).path("text");

            // Generated text is empty
            if (textNode.isMissingNode()
                    || textNode.asText().isBlank()) {

                throw new AiServiceException(
                        "Gemini AI did not generate an email reply",
                        HttpStatus.BAD_GATEWAY
                );
            }

            return textNode.asText();

        } catch (WebClientResponseException exception) {

            // Preserve Gemini's original HTTP status
            throw new AiServiceException(
                    "Gemini API error: " + exception.getStatusText(),
                    exception.getStatusCode()
            );
        }
    }
}