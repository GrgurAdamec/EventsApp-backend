package com.example.eventsappbackend.controller;

import com.example.eventsappbackend.model.Event;
import com.example.eventsappbackend.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/eventsApi/events")
@CrossOrigin(origins = "http://localhost:4200")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable String id) {
        return eventService.getEventById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Event> addEvent(@RequestBody Event newEvent) {
        Event saved = eventService.addEvent(newEvent);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(@PathVariable String id, @RequestBody Event updatedEvent) {
        updatedEvent.setId(id);
        Optional<Event> updated = eventService.updateEvent(updatedEvent);
        return updated.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable String id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public List<Event> getEventsByUser(@PathVariable String userId) {
        return eventService.getEventByUser(userId);
    }

    @PostMapping("/{eventId}/join/{userId}")
    public ResponseEntity<Event> joinEvent(@PathVariable String eventId, @PathVariable String userId) {
        try {
            Event updated = eventService.joinEvent(eventId, userId);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{eventId}/leave/{userId}")
    public ResponseEntity<Event> leaveEvent(@PathVariable String eventId, @PathVariable String userId) {
        try {
            Event updated = eventService.leaveEvent(eventId, userId);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{eventId}/attending/{userId}")
    public ResponseEntity<Boolean> isUserAttending(@PathVariable String eventId, @PathVariable String userId) {
        boolean attending = eventService.isUserAttending(eventId, userId);
        return ResponseEntity.ok(attending);
    }
}
