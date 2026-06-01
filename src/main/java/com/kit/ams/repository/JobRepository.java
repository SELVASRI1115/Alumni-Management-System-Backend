package com.kit.ams.repository;

import com.kit.ams.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByAlumniId(Long alumniId);  // ✅ fetch jobs by alumni
}
