package com.learnathon.supportanalytics.service;

import com.learnathon.supportanalytics.dto.DashboardStatsDTO;
import com.learnathon.supportanalytics.entity.ChatMessage;
import com.learnathon.supportanalytics.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class DashboardService {

    private final ChatMessageRepository repository;

    private static final Set<String> STOPWORDS = Set.of(
            "the","is","a","an","and","or","but","if","to","of",
            "in","on","for","with","this","that","it","was","are",
            "i","we","you","they","my","our"
    );

    public DashboardService(ChatMessageRepository repository) {
        this.repository = repository;
    }

    public DashboardStatsDTO getStats(String startDate, String endDate) {

        List<ChatMessage> messages;

        // ✅ Handle empty or null dates safely
        if (startDate == null || startDate.isEmpty()
                || endDate == null || endDate.isEmpty()) {

            messages = repository.findAll();

        } else {

            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            LocalDateTime startDateTime = start.atStartOfDay();
            LocalDateTime endDateTime = end.atTime(23, 59, 59);

            messages = repository.findByTimestampBetween(startDateTime, endDateTime);
        }

        long positive = 0;
        long negative = 0;
        long neutral = 0;

        Map<String, Long> moodMap = new HashMap<>();
        Map<String, Long> sentimentTrend = new HashMap<>();
        Map<String, Long> positiveTrend = new HashMap<>();
        Map<String, Long> negativeTrend = new HashMap<>();
        Map<String, Long> wordFrequency = new HashMap<>();

        boolean highRisk = false;

        for (ChatMessage message : messages) {

            String sentiment = message.getSentiment();

            // ✅ Sentiment Count (null safe)
            if ("positive".equalsIgnoreCase(sentiment)) {
                positive++;
            } else if ("negative".equalsIgnoreCase(sentiment)) {
                negative++;
            } else {
                neutral++;
            }

            // ✅ Mood Count
            if (message.getMood() != null) {
                moodMap.put(
                        message.getMood(),
                        moodMap.getOrDefault(message.getMood(), 0L) + 1
                );
            }

            // ✅ Trend (by date)
            if (message.getTimestamp() != null) {

                String date = message.getTimestamp()
                        .toLocalDate()
                        .toString();

                sentimentTrend.put(
                        date,
                        sentimentTrend.getOrDefault(date, 0L) + 1
                );

                if ("positive".equalsIgnoreCase(sentiment)) {
                    positiveTrend.put(
                            date,
                            positiveTrend.getOrDefault(date, 0L) + 1
                    );
                }

                if ("negative".equalsIgnoreCase(sentiment)) {
                    negativeTrend.put(
                            date,
                            negativeTrend.getOrDefault(date, 0L) + 1
                    );
                }
            }

            // ✅ High Risk Detection
            if ("angry".equalsIgnoreCase(message.getMood())
                    || ( message.getPolarity() < -0.7)) {
                highRisk = true;
            }

            // ✅ Negative Keyword Extraction
            if ("negative".equalsIgnoreCase(sentiment)
                    && message.getMessage() != null) {

                String[] words = message.getMessage()
                        .toLowerCase()
                        .replaceAll("[^a-z ]", "")
                        .split("\\s+");

                for (String word : words) {
                    if (!STOPWORDS.contains(word) && word.length() > 3) {
                        wordFrequency.put(
                                word,
                                wordFrequency.getOrDefault(word, 0L) + 1
                        );
                    }
                }
            }
        }

        DashboardStatsDTO stats = new DashboardStatsDTO();

        stats.setPositiveCount(positive);
        stats.setNegativeCount(negative);
        stats.setNeutralCount(neutral);
        stats.setTotalMessages(messages.size());
        stats.setMoodCounts(moodMap);
        stats.setSentimentTrend(sentimentTrend);
        stats.setPositiveTrend(positiveTrend);
        stats.setNegativeTrend(negativeTrend);

        // ✅ Top 5 Complaint Words
        List<String> topWords = wordFrequency.entrySet()
                .stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();

        stats.setTopComplaintWords(topWords);

        // ✅ Risk Level
        if (highRisk) {
            stats.setRiskLevel("HIGH");
            stats.setRecommendation("Escalate Immediately");
        } else {
            stats.setRiskLevel("NORMAL");
            stats.setRecommendation("No immediate action required");
        }

        // ✅ Service Health Score (FIXED integer division issue)
        double total = messages.size();

        double positivePercent = total == 0 ? 0 :
                ((double) positive / total) * 100;

        double negativePercent = total == 0 ? 0 :
                ((double) negative / total) * 100;

        int healthScore =
                (int) (((positivePercent - negativePercent) + 100) / 2);

        stats.setServiceHealthScore(healthScore);

        if (healthScore >= 75) {
            stats.setHealthStatus("Good");
        } else if (healthScore >= 50) {
            stats.setHealthStatus("Moderate");
        } else {
            stats.setHealthStatus("Critical");
        }

        return stats;
    }
}