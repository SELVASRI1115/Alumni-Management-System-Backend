package com.kit.ams.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private LocalDateTime date;

    private String location;

    // Admin who created the event
    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = false)
    private User admin;

    // Alumni participants
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<EventParticipation> participants = new HashSet<>();

    // Constructors
    public Event() {}

    public Event(String title, String description, LocalDateTime date, String location, User admin) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.location = location;
        this.admin = admin;
    }

    // Getters & Setters
    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public User getAdmin() { return admin; }
    public void setAdmin(User admin) { this.admin = admin; }

    public Set<EventParticipation> getParticipants() { return participants; }
    public void setParticipants(Set<EventParticipation> participants) { this.participants = participants; }
}
