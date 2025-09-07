package com.example.eventsappbackend.repository;

import com.example.eventsappbackend.model.Comment;

import java.util.List;
import java.util.Optional;

public interface ICommentRepository {
    List<Comment> getAll();
    List<Comment> getCommentsbyEvent(String eventId);
    List<Comment> getCommentsByUser(String userId);
    Optional<Comment> addComment(Comment comment);
    Optional<Comment> updateComment(Comment comment);
    void deleteComment(String commentId);
}
