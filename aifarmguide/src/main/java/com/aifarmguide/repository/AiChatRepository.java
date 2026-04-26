package com.aifarmguide.repository;

import com.aifarmguide.model.AiChat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AiChatRepository extends JpaRepository<AiChat, Long> {
    List<AiChat> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<AiChat> findTop20ByUserIdOrderByCreatedAtAsc(Long userId);
}
