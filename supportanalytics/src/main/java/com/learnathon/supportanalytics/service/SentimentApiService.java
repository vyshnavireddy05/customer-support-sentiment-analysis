package com.learnathon.supportanalytics.service;

import com.learnathon.supportanalytics.dto.SentimentResponseDTO;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class SentimentApiService {

    private final RestTemplate restTemplate;

    public SentimentApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private final String API_URL = "http://localhost:8000/analyze";

    public SentimentResponseDTO analyze(String message) {

        Map<String, String> request = new HashMap<>();
        request.put("message", message);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(request, headers);

        ResponseEntity<SentimentResponseDTO> response =
                restTemplate.postForEntity(API_URL, entity, SentimentResponseDTO.class);

        return response.getBody();
    }
}