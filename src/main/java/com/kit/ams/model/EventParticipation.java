package com.kit.ams.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "event_participations")
public class EventParticipation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Alumni participating
    @ManyToOne
    @JoinColumn(name = "alumni_id", nullable = false)
    @JsonIgnoreProperties({"participants", "password"}) // ✅ hide recursion + password
    private User alumni;

    // Event they are joining
    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    @JsonBackReference // ✅ prevent event from being serialized again
    private Event event;

    public EventParticipation() {}

    public EventParticipation(User alumni, Event event) {
        this.alumni = alumni;
        this.event = event;
    }

    public Long getId() {
        return id;
    }

    public User getAlumni() {
        return alumni;
    }

    public void setAlumni(User alumni) {
        this.alumni = alumni;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }
}
