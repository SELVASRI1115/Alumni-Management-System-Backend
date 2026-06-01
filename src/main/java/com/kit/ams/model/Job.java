package com.kit.ams.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private String company;

    private String location;

    @Column(nullable = false)
    private LocalDateTime postedAt = LocalDateTime.now();

    // Alumni who posted the job
    @ManyToOne
    @JoinColumn(name = "alumni_id", nullable = false)
    private User alumni;

    // Constructors
    public Job() {}

    public Job(String title, String description, String company, String location, User alumni) {
        this.title = title;
        this.description = description;
        this.company = company;
        this.location = location;
        this.alumni = alumni;
    }

    // Getters & Setters
    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDateTime getPostedAt() { return postedAt; }
    public void setPostedAt(LocalDateTime postedAt) { this.postedAt = postedAt; }

    public User getAlumni() { return alumni; }
    public void setAlumni(User alumni) { this.alumni = alumni; }
}
