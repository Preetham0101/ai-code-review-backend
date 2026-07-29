package com.preetham.aicodereview.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.preetham.aicodereview.dto.AIReviewResult;
import com.preetham.aicodereview.dto.gemini.GeminiResponse;
import com.preetham.aicodereview.service.AiReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiReviewServiceImpl implements AiReviewService {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Override
    public AIReviewResult reviewCode(String code) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent?key="
                        + apiKey;

        String prompt = """
                You are a Senior Java Code Reviewer.

                Review the following Java code.

                Return ONLY valid JSON.

                Do NOT return markdown.

                Do NOT return explanations.

                Return exactly in this format:

                {
                  "score": 0,
                  "bugs": "",
                  "performance": "",
                  "security": "",
                  "bestPractices": "",
                  "improvedCode": ""
                }

                Code:

                """ + code;

        Map<String, Object> body = Map.of(
                "contents",
                List.of(
                        Map.of(
                                "parts",
                                List.of(
                                        Map.of(
                                                "text", prompt
                                        )
                                )
                        )
                )
        );

        try {

            GeminiResponse response = restClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(GeminiResponse.class);

            if (response == null ||
                    response.getCandidates() == null ||
                    response.getCandidates().isEmpty()) {

                throw new RuntimeException("No AI response received.");
            }

            String json = response.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText();

            // Remove Markdown if Gemini wraps JSON in ```json ... ```
            json = json.replace("```json", "")
                    .replace("```", "")
                    .trim();

            AIReviewResult result = objectMapper.readValue(json, AIReviewResult.class);

// Save original Gemini JSON
            result.setRawResponse(json);

            return result;

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate AI review: " + e.getMessage(), e);
        }
    }
}