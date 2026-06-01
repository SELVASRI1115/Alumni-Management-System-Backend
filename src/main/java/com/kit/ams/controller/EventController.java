package com.kit.ams.controller;
import com.kit.ams.dto.EventParticipationRequest;
import com.kit.ams.model.Event;
import com.kit.ams.model.EventParticipation;
import com.kit.ams.model.Role; 
import com.kit.ams.model.User;
import com.kit.ams.service.EventParticipationService;
import com.kit.ams.service.EventService;
import com.kit.ams.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "http://localhost:5173")
public class EventController {

    @Autowired
    private EventService eventService;

    @Autowired
    private EventParticipationService participationService;

    @Autowired
    private UserService userService;

    @PostMapping("/{adminId}")
    public Event createEvent(@PathVariable Long adminId, @RequestBody Event event) {
        User admin = userService.getUserById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found with id " + adminId));

        event.setAdmin(admin);
        if (event.getDate() == null) {
            event.setDate(LocalDateTime.now().plusDays(7));
        }
        return eventService.saveEvent(event);
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @PostMapping("/{eventId}/participate")
    public EventParticipation participateInEvent(
            @PathVariable Long eventId,
            @RequestBody EventParticipationRequest request
    ) {
        Event event = eventService.getEventById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id " + eventId));

        User alumni = userService.getUserByEmail(request.getEmail())
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setName(request.getName());
                    newUser.setEmail(request.getEmail());
                    newUser.setPassword("defaultPassword");
                    newUser.setRole(Role.ALUMNI); // ✅ FIXED: Use enum instead of String
                    return userService.saveUser(newUser);
                });

        EventParticipation participation = new EventParticipation(alumni, event);
        return participationService.saveParticipation(participation);
    }

    @GetMapping("/{eventId}/participants")
    public List<EventParticipation> getParticipants(@PathVariable Long eventId) {
        return participationService.getByEventId(eventId);
    }

    @DeleteMapping("/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return "Event deleted with id " + id;
    }
}