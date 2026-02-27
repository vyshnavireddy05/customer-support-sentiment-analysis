package com.learnathon.supportanalytics.controller;

import com.learnathon.supportanalytics.dto.BulkAnalyticsResponseDTO;
import com.learnathon.supportanalytics.service.BulkAnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bulk")
@CrossOrigin
public class BulkAnalyticsController {

    @Autowired
    private BulkAnalyticsService bulkAnalyticsService;

    @PostMapping("/analyze")
    public BulkAnalyticsResponseDTO analyze(@RequestBody List<Map<String, String>> payload) {

        List<String> messages = payload.stream()
                .map(m -> m.get("message"))
                .collect(Collectors.toList());

        return bulkAnalyticsService.analyzeBulk(messages);
    }
}