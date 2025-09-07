package com.example.eventsappbackend.service;

import com.example.eventsappbackend.model.Event;
import com.example.eventsappbackend.repository.EventRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository repo;

    public EventService(EventRepository repo) {
        this.repo = repo;
    }

    public List<Event> getAll() {
        return repo.findAll().stream()
                .filter(e -> e.getDate() != null && !e.getDate().isBefore(LocalDateTime.now()))
                .toList();
    }

    public Optional<Event> getEventById(String id) {
        return repo.findById(id);
    }

    public Event addEvent(Event newEvent) {
        return repo.save(newEvent);
    }

    public Optional<Event> updateEvent(Event update) {
        if (update.getId() == null) return Optional.empty();
        if (!repo.existsById(update.getId())) return Optional.empty();
        return Optional.of(repo.save(update));
    }

    public void deleteEvent(String id) {
        repo.deleteById(id);
    }

    public List<Event> getEventByUser(String userId) {
        return repo.findByCreatedBy(userId).stream()
                .filter(e -> e.getDate() != null && !e.getDate().isBefore(LocalDateTime.now()))
                .toList();
    }

    @Transactional
    public Event joinEvent(String eventId, String userId) {
        Event e = repo.findById(eventId).orElseThrow(() ->
                new NoSuchElementException("Event not found: " + eventId));
        List<String> attendees = e.getAttendees();
        if (!attendees.contains(userId)) {
            attendees.add(userId);
        }
        return repo.save(e);
    }

    @Transactional
    public Event leaveEvent(String eventId, String userId) {
        Event e = repo.findById(eventId).orElseThrow(() ->
                new NoSuchElementException("Event not found: " + eventId));
        e.getAttendees().remove(userId);
        return repo.save(e);
    }

    public boolean isUserAttending(String eventId, String userId) {
        return repo.findById(eventId)
                .map(e -> e.getAttendees() != null && e.getAttendees().contains(userId))
                .orElse(false);
    }
}
