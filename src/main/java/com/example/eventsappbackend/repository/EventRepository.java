package com.example.eventsappbackend.repository;

import com.example.eventsappbackend.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public interface EventRepository extends JpaRepository<Event, String> {
    List<Event> findByCreatedBy(String userId);
}
