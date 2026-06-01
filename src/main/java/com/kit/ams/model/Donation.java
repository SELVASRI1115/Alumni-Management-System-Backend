package com.kit.ams.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "donations")
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String purpose; // e.g. "Scholarship", "Library Fund", etc.

    private LocalDateTime donatedAt = LocalDateTime.now();

    // Alumni donor
    @ManyToOne
    @JoinColumn(name = "alumni_id", nullable = false)
    private User alumni;

    // Constructors
    public Donation() {}

    public Donation(Double amount, String purpose, User alumni) {
        this.amount = amount;
        this.purpose = purpose;
        this.alumni = alumni;
    }

    // Getters & Setters
    public Long getId() { return id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public LocalDateTime getDonatedAt() { return donatedAt; }
    public void setDonatedAt(LocalDateTime donatedAt) { this.donatedAt = donatedAt; }

    public User getAlumni() { return alumni; }
    public void setAlumni(User alumni) { this.alumni = alumni; }
}
