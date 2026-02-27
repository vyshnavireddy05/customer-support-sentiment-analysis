package com.learnathon.supportanalytics.dto;

import java.util.List;
import java.util.Map;

public class DashboardStatsDTO {

    private long totalMessages;
    private long positiveCount;
    private long negativeCount;
    private long neutralCount;
    private Map<String, Long> moodCounts;
    private Map<String, Long> sentimentTrend;
    private Map<String, Long> positiveTrend;
    private Map<String, Long> negativeTrend;
    private List<String> topComplaintWords;
    private String riskLevel;
    private String recommendation;
    private int serviceHealthScore;
    private String healthStatus;
    public DashboardStatsDTO() {}

    public long getTotalMessages() { return totalMessages; }
    public void setTotalMessages(long totalMessages) { this.totalMessages = totalMessages; }

    public long getPositiveCount() { return positiveCount; }
    public void setPositiveCount(long positiveCount) { this.positiveCount = positiveCount; }

    public long getNegativeCount() { return negativeCount; }
    public void setNegativeCount(long negativeCount) { this.negativeCount = negativeCount; }

    public long getNeutralCount() { return neutralCount; }
    public void setNeutralCount(long neutralCount) { this.neutralCount = neutralCount; }

    public Map<String, Long> getMoodCounts() { return moodCounts; }
    public void setMoodCounts(Map<String, Long> moodCounts) { this.moodCounts = moodCounts; }

    public Map<String, Long> getSentimentTrend() { return sentimentTrend; }
    public void setSentimentTrend(Map<String, Long> sentimentTrend) { this.sentimentTrend = sentimentTrend; }

	public void setPositiveTrend(Map<String, Long> positiveTrend2) {
		this.positiveTrend=positiveTrend2;
		
	}

	public void setNegativeTrend(Map<String, Long> negativeTrend2) {
		this.negativeTrend=negativeTrend2;
		
	}
	
	public void setTopComplaintWords(List<String> words) {
	    this.topComplaintWords = words;
	}

	public void setRiskLevel(String string) {
		this.riskLevel=string;
	}

	public void setRecommendation(String string) {
		// TODO Auto-generated method stub
		this.recommendation=string;
	}

	public void setHealthStatus(String string) {
		// TODO Auto-generated method stub
		this.healthStatus=string;
	}

	public void setServiceHealthScore(int healthScore) {
		// TODO Auto-generated method stub
		this.serviceHealthScore=healthScore;
	}
}