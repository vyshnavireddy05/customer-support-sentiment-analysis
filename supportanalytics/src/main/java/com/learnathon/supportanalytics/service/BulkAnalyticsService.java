package com.learnathon.supportanalytics.service;

import com.learnathon.supportanalytics.dto.BulkAnalyticsResponseDTO;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class BulkAnalyticsService {

    // 🔹 Strong Stop Words Filtering
    private static final Set<String> STOP_WORDS = Set.of(
            "the","is","a","an","and","or","but","to","of",
            "in","on","for","with","this","that","it","was",
            "are","as","at","be","by","have","has","had",
            "they","them","their","from","very","just","like",
            "would","could","should","about","there",
            "what","when","where","which","also",
            "been","being","because","into","than",
            "then","after","before","more","most"
    );

    public BulkAnalyticsResponseDTO analyzeBulk(List<String> messages) {

        int positive = 0;
        int negative = 0;
        int neutral = 0;

        Map<String, Integer> positiveWords = new HashMap<>();
        Map<String, Integer> negativeWords = new HashMap<>();

        for (String message : messages) {

            String sentiment = detectSentiment(message);

            if ("Positive".equals(sentiment)) positive++;
            else if ("Negative".equals(sentiment)) negative++;
            else neutral++;

            extractKeywords(message, sentiment, positiveWords, negativeWords);
        }

        BulkAnalyticsResponseDTO response = new BulkAnalyticsResponseDTO();

        response.setTotalMessages(messages.size());
        response.setPositiveCount(positive);
        response.setNegativeCount(negative);
        response.setNeutralCount(neutral);

        // 🔥 Only send Top 50 words (important for performance)
        response.setPositiveKeywordFrequency(getTopWordFrequency(positiveWords, 50));
        response.setNegativeKeywordFrequency(getTopWordFrequency(negativeWords, 50));

        response.setRecommendations(generateRecommendations(
                positive, negative, negativeWords
        ));

        return response;
    }

    // 🔹 Basic Rule-Based Sentiment Detection
    private String detectSentiment(String message) {

        if (message == null) return "Neutral";

        String text = message.toLowerCase();

        if (text.contains("good") ||
            text.contains("excellent") ||
            text.contains("helpful") ||
            text.contains("great") ||
            text.contains("amazing"))
            return "Positive";

        if (text.contains("bad") ||
            text.contains("delay") ||
            text.contains("refund") ||
            text.contains("slow") ||
            text.contains("poor"))
            return "Negative";

        return "Neutral";
    }

    // 🔹 Keyword Extraction
    private void extractKeywords(String message,
                                 String sentiment,
                                 Map<String, Integer> positiveWords,
                                 Map<String, Integer> negativeWords) {

        if (message == null) return;

        String cleaned = message
                .toLowerCase()
                .replaceAll("[^a-z ]", "");

        String[] words = cleaned.split("\\s+");

        for (String word : words) {

            if (word.length() < 4) continue;
            if (STOP_WORDS.contains(word)) continue;

            if ("Positive".equals(sentiment)) {
                positiveWords.put(word,
                        positiveWords.getOrDefault(word, 0) + 1);
            }

            if ("Negative".equals(sentiment)) {
                negativeWords.put(word,
                        negativeWords.getOrDefault(word, 0) + 1);
            }
        }
    }

    // 🔥 Return only top N words sorted by frequency
    private Map<String, Integer> getTopWordFrequency(Map<String, Integer> map, int limit) {

        return map.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(limit)
                .collect(
                        LinkedHashMap::new,
                        (m, e) -> m.put(e.getKey(), e.getValue()),
                        LinkedHashMap::putAll
                );
    }

    // 🔹 Smart Recommendation Engine
    private List<String> generateRecommendations(int positive,
                                                 int negative,
                                                 Map<String, Integer> negativeWords) {

        List<String> rec = new ArrayList<>();

        if (negative > positive) {
            rec.add("High negative sentiment detected. Immediate service improvement required.");
        }

        if (negativeWords.containsKey("refund")) {
            rec.add("Multiple refund complaints detected. Review refund workflow.");
        }

        if (negativeWords.containsKey("delay")) {
            rec.add("Delivery delays are frequently mentioned. Improve logistics process.");
        }

        if (negativeWords.containsKey("support")) {
            rec.add("Customer support issues detected. Improve response time and service quality.");
        }

        if (positive > negative) {
            rec.add("Customer satisfaction is strong. Maintain service quality.");
        }

        return rec;
    }
}