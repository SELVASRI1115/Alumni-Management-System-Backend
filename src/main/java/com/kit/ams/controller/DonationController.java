
package com.kit.ams.controller;

import com.kit.ams.model.Donation;
import com.kit.ams.model.User;
import com.kit.ams.service.DonationService;
import com.kit.ams.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
 @CrossOrigin(origins = "http://localhost:5173")
public class DonationController {

    @Autowired
    private DonationService donationService;

    @Autowired
    private UserService userService;

    // Alumni makes a donation
    @PostMapping("/{alumniId}")
    public Donation createDonation(@PathVariable Long alumniId, @RequestBody Donation donation) {
        User alumni = userService.getUserById(alumniId)
                .orElseThrow(() -> new RuntimeException("Alumni not found with id " + alumniId));

        donation.setAlumni(alumni);
        return donationService.saveDonation(donation);
    }

    // Get all donations
    @GetMapping
    public List<Donation> getAllDonations() {
        return donationService.getAllDonations();
    }

    // Get donation by ID
    @GetMapping("/{id}")
    public Donation getDonationById(@PathVariable Long id) {
        return donationService.getDonationById(id)
                .orElseThrow(() -> new RuntimeException("Donation not found with id " + id));
    }

    // Delete donation
    @DeleteMapping("/{id}")
    public String deleteDonation(@PathVariable Long id) {
        donationService.deleteDonation(id);
        return "Donation deleted with id " + id;
    }
}
