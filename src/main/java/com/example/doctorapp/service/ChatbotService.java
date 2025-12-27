package com.example.doctorapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.HashMap;
import java.util.Map;

@Service
public class ChatbotService {

    @Value("${app.ollama.url:http://localhost:11434/api/generate}")
    private String apiUrl;

    @Value("${app.ollama.model:llama3.1:8b}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();

    public String ask(String userMessage) {

        // 1) Build prompt
        String prompt =
                "You are a helpful but careful medical assistant. " +
                "Give only general, high-level guidance about health, " +
                "never a diagnosis, and always recommend seeing a doctor.\n\n" +
                "User question: " + userMessage;

        // 2) Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // 3) Body for Ollama /api/generate
        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("prompt", prompt);
        body.put("stream", false); // get one completed response as JSON

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> response =
                    restTemplate.postForEntity(apiUrl, request, Map.class);

            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                return "Chatbot error: received unexpected response from AI service.";
            }

            Object respText = response.getBody().get("response");
            if (respText == null) {
                return "Chatbot returned an empty response.";
            }

            return respText.toString();

        } catch (RestClientException e) {
            e.printStackTrace();
            return "Chatbot is currently unavailable (error talking to local AI model). " +
                   "Please try again later.";
        }
    }
}
