package com.kit.ams.controller;

import com.kit.ams.model.MentorshipEvent;
import com.kit.ams.model.Student;
import com.kit.ams.repository.MentorshipEventRepository;
import com.kit.ams.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mentorship-events")
@CrossOrigin(origins = "http://localhost:5173")
public class MentorshipEventController {

    @Autowired
    private MentorshipEventRepository eventRepo;

    @Autowired
    private StudentRepository studentRepo;

    // GET all events
    @GetMapping
    public List<MentorshipEvent> getAllEvents() {
        return eventRepo.findAll();
    }

    // GET single event by ID
    @GetMapping("/{id}")
    public ResponseEntity<MentorshipEvent> getEventById(@PathVariable Long id) {
        return eventRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST create new event
    @PostMapping
    public MentorshipEvent createEvent(@RequestBody MentorshipEvent event) {
        return eventRepo.save(event);
    }

    // PUT update existing event
    @PutMapping("/{id}")
    public ResponseEntity<MentorshipEvent> updateEvent(@PathVariable Long id, @RequestBody MentorshipEvent updatedEvent) {
        return eventRepo.findById(id).map(event -> {
            event.setTitle(updatedEvent.getTitle());
            event.setDescription(updatedEvent.getDescription());
            event.setStartDate(updatedEvent.getStartDate());
            event.setEndDate(updatedEvent.getEndDate());
            event.setMaxParticipants(updatedEvent.getMaxParticipants());
            event.setRegisteredCount(updatedEvent.getRegisteredCount());
            return ResponseEntity.ok(eventRepo.save(event));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE event by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        if (eventRepo.existsById(id)) {
            eventRepo.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Register student for event (no DTO, no extra entity)
    @PostMapping("/{eventId}/register")
    public ResponseEntity<String> registerStudent(@PathVariable Long eventId, @RequestBody Student studentPayload) {
        Optional<MentorshipEvent> eventOpt = eventRepo.findById(eventId);
        if (eventOpt.isEmpty()) return ResponseEntity.status(404).body("Event not found");

        MentorshipEvent event = eventOpt.get();

        if (event.getRegisteredCount() >= event.getMaxParticipants()) {
            return ResponseEntity.status(400).body("Event is full");
        }

        // Check if student exists by email
        Student student = studentRepo.findByEmail(studentPayload.getEmail());
        if (student == null) {
            student = new Student();
            student.setName(studentPayload.getName());
            student.setEmail(studentPayload.getEmail());
            student.setDepartment(studentPayload.getDepartment());
            student.setYear(studentPayload.getYear());
            student = studentRepo.save(student);
        }

        // Increment registration count
        event.setRegisteredCount(event.getRegisteredCount() + 1);
        eventRepo.save(event);

        return ResponseEntity.ok("Registered successfully");
    }
}