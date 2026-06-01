package com.kit.ams.service;

import com.kit.ams.model.EventParticipation;
import com.kit.ams.repository.EventParticipationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventParticipationService {

    @Autowired
    private EventParticipationRepository participationRepository;

    public EventParticipation saveParticipation(EventParticipation participation) {
        return participationRepository.save(participation);
    }

    public List<EventParticipation> getByEventId(Long eventId) {
        return participationRepository.findByEventId(eventId);
    }
}