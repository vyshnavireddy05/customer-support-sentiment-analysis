package com.learnathon.supportanalytics.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;

@Entity
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String message;
    private String sentiment;
    private String mood;
    private double confidence;
    private double polarity;
    private LocalDateTime timestamp;

    // 🔥 AUTO SET TIMESTAMP BEFORE INSERT
    @PrePersist
    protected void onCreate() {
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getMessage() { return message; }
    public String getSentiment() { return sentiment; }
    public String getMood() { return mood; }
    public double getConfidence() { return confidence; }
    public double getPolarity() { return polarity; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setMessage(String message) { this.message = message; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }
    public void setMood(String mood) { this.mood = mood; }
    public void setConfidence(double confidence) { this.confidence = confidence; }
    public void setPolarity(double polarity) { this.polarity = polarity; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}