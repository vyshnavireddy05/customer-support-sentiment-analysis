package com.learnathon.supportanalytics.dto;

import java.util.List;
import java.util.Map;

public class BulkAnalyticsResponseDTO {

    private int totalMessages;
    private int positiveCount;
    private int negativeCount;
    private int neutralCount;

    private Map<String, Integer> positiveKeywordFrequency;
    private Map<String, Integer> negativeKeywordFrequency;

    private List<String> recommendations;

    public int getTotalMessages() { return totalMessages; }
    public void setTotalMessages(int totalMessages) { this.totalMessages = totalMessages; }

    public int getPositiveCount() { return positiveCount; }
    public void setPositiveCount(int positiveCount) { this.positiveCount = positiveCount; }

    public int getNegativeCount() { return negativeCount; }
    public void setNegativeCount(int negativeCount) { this.negativeCount = negativeCount; }

    public int getNeutralCount() { return neutralCount; }
    public void setNeutralCount(int neutralCount) { this.neutralCount = neutralCount; }

    public Map<String, Integer> getPositiveKeywordFrequency() {
        return positiveKeywordFrequency;
    }

    public void setPositiveKeywordFrequency(Map<String, Integer> positiveKeywordFrequency) {
        this.positiveKeywordFrequency = positiveKeywordFrequency;
    }

    public Map<String, Integer> getNegativeKeywordFrequency() {
        return negativeKeywordFrequency;
    }

    public void setNegativeKeywordFrequency(Map<String, Integer> negativeKeywordFrequency) {
        this.negativeKeywordFrequency = negativeKeywordFrequency;
    }

    public List<String> getRecommendations() { return recommendations; }
    public void setRecommendations(List<String> recommendations) {
        this.recommendations = recommendations;
    }
}