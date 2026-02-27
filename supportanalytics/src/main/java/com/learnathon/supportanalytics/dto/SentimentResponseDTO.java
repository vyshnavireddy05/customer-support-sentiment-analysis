package com.learnathon.supportanalytics.dto;

public class SentimentResponseDTO {

    private String sentiment;
    private String mood;
    private double polarity;
    private double confidence;

    // Default constructor (VERY IMPORTANT for JSON mapping)
    public SentimentResponseDTO() {
    }

    // Getters
    public String getSentiment() {
        return sentiment;
    }

    public String getMood() {
        return mood;
    }

    public double getPolarity() {
        return polarity;
    }

    public double getConfidence() {
        return confidence;
    }

    // Setters
    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public void setPolarity(double polarity) {
        this.polarity = polarity;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }
}