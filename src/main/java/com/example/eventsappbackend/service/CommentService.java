package com.example.eventsappbackend.service;

import com.example.eventsappbackend.model.Comment;
import com.example.eventsappbackend.repository.CommentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository repo;

    public CommentService(CommentRepository repo) {
        this.repo = repo;
    }

    public List<Comment> getAll() {
        return repo.findAll();
    }

    public List<Comment> getCommentsByEvent(String eventId) {
        return repo.findByEventId(eventId);
    }

    public List<Comment> getCommentsByUser(String userId) {
        return repo.findByUserId(userId);
    }

    public Comment addComment(Comment comment) {
        return repo.save(comment);
    }

    @Transactional
    public Optional<Comment> updateComment(Comment comment) {
        if (comment.getId() == null || !repo.existsById(comment.getId())) {
            return Optional.empty();
        }
        return Optional.of(repo.save(comment));
    }

    public void deleteComment(String id) {
        repo.deleteById(id);
    }
}
