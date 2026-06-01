package com.kit.ams.controller;

import com.kit.ams.dto.AlumniDto;
import com.kit.ams.model.Alumni;
import com.kit.ams.repository.AlumniRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/alumni")
@CrossOrigin(origins = "http://localhost:5173")
public class AlumniController {

    private static final Logger logger = LoggerFactory.getLogger(AlumniController.class);

    @Autowired
    private AlumniRepository alumniRepository;

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentAlumni(@AuthenticationPrincipal User user) {
        try {
            if (user == null || user.getUsername() == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not authenticated");
            }

            String email = user.getUsername();
            Optional<Alumni> alumniOpt = alumniRepository.findByEmail(email);
            if (alumniOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Alumni not found");
            }

            return ResponseEntity.ok(alumniOpt.get());
        } catch (Exception e) {
            logger.error("Error fetching current alumni", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alumni> getAlumniById(@PathVariable Long id) {
        return alumniRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")
    public List<Alumni> getAllAlumni() {
        return alumniRepository.findAll();
    }

    @PostMapping("/create")
    public ResponseEntity<String> createAlumni(
            @Valid @ModelAttribute AlumniDto dto,
            @RequestParam(required = false) MultipartFile profileImage
    ) {
        try {
            if (alumniRepository.findByEmail(dto.getEmail()).isPresent()) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
            }

            Alumni alumni = new Alumni();
            populateAlumniFields(alumni, dto, profileImage);
            alumniRepository.save(alumni);

            return ResponseEntity.ok("Alumni profile created successfully");
        } catch (Exception e) {
            logger.error("Error creating alumni", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<String> updateAlumni(
            @PathVariable Long id,
            @Valid @ModelAttribute AlumniDto dto,
            @RequestParam(required = false) MultipartFile profileImage
    ) {
        try {
            Optional<Alumni> optionalAlumni = alumniRepository.findById(id);
            if (optionalAlumni.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Alumni not found");
            }

            Alumni alumni = optionalAlumni.get();

            if (!alumni.getEmail().equals(dto.getEmail()) &&
                alumniRepository.findByEmail(dto.getEmail()).isPresent()) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
            }

            populateAlumniFields(alumni, dto, profileImage);
            alumniRepository.save(alumni);

            return ResponseEntity.ok("Alumni profile updated successfully");
        } catch (Exception e) {
            logger.error("Error updating alumni", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    // ✅ Serve base64 image directly
    @GetMapping("/{id}/image")
    public ResponseEntity<String> getProfileImage(@PathVariable Long id) {
        Optional<Alumni> alumni = alumniRepository.findById(id);
        if (alumni.isPresent() && alumni.get().getProfileImage() != null) {
            String base64Image = Base64.getEncoder().encodeToString(alumni.get().getProfileImage());
            return ResponseEntity.ok(base64Image);
        }
        return ResponseEntity.ok(null); // ✅ frontend handles null
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteAlumni(@PathVariable Long id) {
        if (!alumniRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Alumni not found");
        }
        alumniRepository.deleteById(id);
        return ResponseEntity.ok("Alumni profile deleted successfully");
    }

    private void populateAlumniFields(Alumni alumni, AlumniDto dto, MultipartFile profileImage) throws Exception {
        alumni.setName(dto.getName());
        alumni.setEmail(dto.getEmail());
        alumni.setCourse(dto.getCourse());
        alumni.setBatch(dto.getBatch());
        alumni.setCompany(dto.getCompany());
        alumni.setDesignation(dto.getDesignation());

        if (profileImage != null && !profileImage.isEmpty()) {
            alumni.setProfileImage(profileImage.getBytes());
        }
    }
}