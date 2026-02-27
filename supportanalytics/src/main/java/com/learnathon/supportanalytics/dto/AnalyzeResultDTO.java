package com.learnathon.supportanalytics.dto;

public class AnalyzeResultDTO {

    private String sentiment;
    private String mood;
    private Double polarity;
    private Double confidence;

    public AnalyzeResultDTO(String sentiment, String mood, Double polarity, Double confidence) {
        this.sentiment = sentiment;
        this.mood = mood;
        this.polarity = polarity;
        this.confidence = confidence;
    }

    public String getSentiment() { return sentiment; }
    public String getMood() { return mood; }
    public Double getPolarity() { return polarity; }
    public Double getConfidence() { return confidence; }
}