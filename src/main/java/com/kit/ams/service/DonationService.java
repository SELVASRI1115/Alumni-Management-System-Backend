package com.kit.ams.service;

import com.kit.ams.model.Donation;
import com.kit.ams.model.User;
import com.kit.ams.repository.DonationRepository;
import com.kit.ams.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DonationService {

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private UserRepository userRepository;

    // Save a donation directly (rarely used)
    public Donation saveDonation(Donation donation) {
        return donationRepository.save(donation);
    }

    // ✅ Alumni makes a donation
    public Donation makeDonation(Long alumniId, Donation donation) {
        User alumni = userRepository.findById(alumniId)
                .orElseThrow(() -> new RuntimeException("Alumni not found with id " + alumniId));
        donation.setAlumni(alumni); // link alumni
        return donationRepository.save(donation);
    }

    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    public Optional<Donation> getDonationById(Long id) {
        return donationRepository.findById(id);
    }

    public void deleteDonation(Long id) {
        donationRepository.deleteById(id);
    }
}
