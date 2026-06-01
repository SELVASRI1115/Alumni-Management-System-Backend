package com.kit.ams.controller;

import com.kit.ams.model.Job;
import com.kit.ams.model.User;
import com.kit.ams.service.JobService;
import com.kit.ams.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173") 
public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private UserService userService;

    // ------------------ Alumni posts a new job ------------------
    @PostMapping("/{alumniId}")
    public Job createJob(@PathVariable Long alumniId, @RequestBody Job job) {
        User alumni = userService.getUserById(alumniId)
                .orElseThrow(() -> new RuntimeException("Alumni not found with id " + alumniId));
        job.setAlumni(alumni);
        return jobService.saveJob(job);
    }

    // ------------------ Get all jobs (students can view) ------------------
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    // ------------------ Get a single job by ID ------------------
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.getJobById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id " + id));
    }

    // ------------------ Get all jobs posted by an alumni ------------------
    @GetMapping("/alumni/{alumniId}")
    public List<Job> getJobsByAlumni(@PathVariable Long alumniId) {
        return jobService.getJobsByAlumni(alumniId);
    }

    // ------------------ Delete a job ------------------
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "Job deleted with id " + id;
    }
}
