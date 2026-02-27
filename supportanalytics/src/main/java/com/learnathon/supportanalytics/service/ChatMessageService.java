package com.learnathon.supportanalytics.service;

import com.learnathon.supportanalytics.dto.SentimentResponseDTO;
import com.learnathon.supportanalytics.entity.ChatMessage;
import com.learnathon.supportanalytics.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ChatMessageService {

    private final ChatMessageRepository repository;
    private final SentimentApiService sentimentApiService;

    public ChatMessageService(ChatMessageRepository repository,
                              SentimentApiService sentimentApiService) {
        this.repository = repository;
        this.sentimentApiService = sentimentApiService;
    }

    public SentimentResponseDTO analyzeAndSave(String message) {

        SentimentResponseDTO response = sentimentApiService.analyze(message);

        ChatMessage chat = new ChatMessage();
        chat.setCustomerName("Anonymous");
        chat.setMessage(message);
        chat.setSentiment(response.getSentiment());
        chat.setMood(response.getMood());
        chat.setPolarity(response.getPolarity());
        chat.setConfidence(response.getConfidence());
        chat.setTimestamp(LocalDateTime.now());

        repository.save(chat);

        return response;
    }
}