package com.kit.ams.service;

import com.kit.ams.model.Alumni;
import com.kit.ams.repository.AlumniRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class AlumniService {

    @Autowired
    private AlumniRepository alumniRepository;

    // 🔍 Get alumni by ID
    public Optional<Alumni> getAlumniById(Long id) {
        return alumniRepository.findById(id);
    }

    // 📋 Get all alumni
    public List<Alumni> getAllAlumni() {
        return alumniRepository.findAll();
    }

    // 🔎 Search by course
    public List<Alumni> getByCourse(String course) {
        return alumniRepository.findByCourse(course);
    }

    // 🔎 Search by batch
    public List<Alumni> getByBatch(String batch) {
        return alumniRepository.findByBatch(batch);
    }

    // 🆕 Create new alumni profile
    public Alumni createAlumni(String fullName, String email, String course, String batch,
                               String company, String designation, MultipartFile profileImage) throws IOException {

        Alumni alumni = new Alumni();
        alumni.setName(fullName);
        alumni.setEmail(email);
        alumni.setCourse(course);
        alumni.setBatch(batch);
        alumni.setCompany(company);
        alumni.setDesignation(designation);

        if (profileImage != null && !profileImage.isEmpty()) {
            alumni.setProfileImage(profileImage.getBytes());
        }

        return alumniRepository.save(alumni);
    }

    // 🖼️ Get profile image as Base64
    public String getProfileImageBase64(Long id) {
        Optional<Alumni> alumni = alumniRepository.findById(id);
        if (alumni.isPresent() && alumni.get().getProfileImage() != null) {
            return Base64.getEncoder().encodeToString(alumni.get().getProfileImage());
        }
        return null;
    }
}