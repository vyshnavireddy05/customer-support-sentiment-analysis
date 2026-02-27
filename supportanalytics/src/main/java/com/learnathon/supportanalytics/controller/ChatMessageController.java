package com.learnathon.supportanalytics.controller;

import com.learnathon.supportanalytics.dto.DashboardStatsDTO;
import com.learnathon.supportanalytics.dto.SentimentResponseDTO;
import com.learnathon.supportanalytics.service.ChatMessageService;
import com.learnathon.supportanalytics.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatMessageController {

    private final ChatMessageService chatService;
    private final DashboardService dashboardService;

    public ChatMessageController(ChatMessageService chatService,
                                 DashboardService dashboardService) {
        this.chatService = chatService;
        this.dashboardService = dashboardService;
    }

    // Analyze single message
    @PostMapping("/analyze")
    public SentimentResponseDTO analyze(@RequestBody Map<String, String> request) {
        return chatService.analyzeAndSave(request.get("message"));
    }

    // Dashboard stats endpoint
    @GetMapping("/stats")
    public DashboardStatsDTO getStats(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        return dashboardService.getStats(startDate, endDate);
    }
}