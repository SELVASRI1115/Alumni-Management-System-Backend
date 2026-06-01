package com.kit.ams.service;

import com.kit.ams.model.MentorshipEvent;
import com.kit.ams.repository.MentorshipEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MentorshipEventService {

    private final MentorshipEventRepository repository;

    @Autowired
    public MentorshipEventService(MentorshipEventRepository repository) {
        this.repository = repository;
    }

    // Get all events
    public List<MentorshipEvent> getAllEvents() {
        return repository.findAll();
    }

    // Get event by ID
    public Optional<MentorshipEvent> getEventById(Long id) {
        return repository.findById(id);
    }

    // Create new event
    public MentorshipEvent createEvent(MentorshipEvent event) {
        return repository.save(event);
    }

    // Update existing event
    public Optional<MentorshipEvent> updateEvent(Long id, MentorshipEvent updatedEvent) {
        return repository.findById(id).map(event -> {
            event.setTitle(updatedEvent.getTitle());
            event.setDescription(updatedEvent.getDescription());
            event.setStartDate(updatedEvent.getStartDate());
            event.setEndDate(updatedEvent.getEndDate());
            event.setMaxParticipants(updatedEvent.getMaxParticipants());
            event.setRegisteredCount(updatedEvent.getRegisteredCount());
            return repository.save(event);
        });
    }

    // Delete event
    public boolean deleteEvent(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}