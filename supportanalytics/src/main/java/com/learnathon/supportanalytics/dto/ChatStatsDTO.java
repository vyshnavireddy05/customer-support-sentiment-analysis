package com.learnathon.supportanalytics.dto;

public class ChatStatsDTO {

    private long totalMessages;
    private long positive;
    private long negative;
    private long neutral;
    private Double averageConfidence;

    public ChatStatsDTO(long totalMessages,
                        long positive,
                        long negative,
                        long neutral,
                        Double averageConfidence) {
        this.totalMessages = totalMessages;
        this.positive = positive;
        this.negative = negative;
        this.neutral = neutral;
        this.averageConfidence = averageConfidence;
    }

    public long getTotalMessages() { return totalMessages; }
    public long getPositive() { return positive; }
    public long getNegative() { return negative; }
    public long getNeutral() { return neutral; }
    public Double getAverageConfidence() { return averageConfidence; }
}