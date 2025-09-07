package com.example.eventsappbackend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "comments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public String id;
    public String userId;
    public String eventId;
    public LocalDateTime timestamp;
    public String content;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;

}
