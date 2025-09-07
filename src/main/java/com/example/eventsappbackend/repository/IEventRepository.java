package com.example.eventsappbackend.repository;

import com.example.eventsappbackend.model.Event;

import java.util.List;
import java.util.Optional;

public interface IEventRepository {
    List<Event> getAll();
    Optional<Event> getEventById(String id);
    Optional<Event> addEvent(Event newEvent);
    Optional<Event> updateEvent(Event event);
    void deleteEvent(String id);
    List<Event> getEventByUser(String userId);
    Optional<Event> joinEvent(String eventId, String userId);
    Optional<Event> leaveEvent(String eventId, String userId);
    Boolean isUserAttending(String eventId, String userId);
}
