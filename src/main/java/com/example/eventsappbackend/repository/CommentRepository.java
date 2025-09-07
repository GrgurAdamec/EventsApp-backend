package com.example.eventsappbackend.repository;

import com.example.eventsappbackend.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public interface CommentRepository extends JpaRepository<Comment, String> {
    List<Comment> findByEventId(String eventId);
    List<Comment> findByUserId(String userId);
}