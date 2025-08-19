package com.example.forumhub.repository;

import com.example.forumhub.domain.Topic;
import com.example.forumhub.domain.StatusTopic;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {
    Page<Topic> findByStatus(StatusTopic status, Pageable pageable);
}
