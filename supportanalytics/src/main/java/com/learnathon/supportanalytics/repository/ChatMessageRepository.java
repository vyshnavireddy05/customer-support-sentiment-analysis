package com.learnathon.supportanalytics.repository;

import com.learnathon.supportanalytics.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findByTimestampBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}