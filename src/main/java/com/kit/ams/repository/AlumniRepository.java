package com.kit.ams.repository;

import com.kit.ams.model.Alumni;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlumniRepository extends JpaRepository<Alumni, Long> {

    // ✅ Safely find by email
    Optional<Alumni> findByEmail(String email);

    // 🔍 Search by course or batch
    List<Alumni> findByCourse(String course);
    List<Alumni> findByBatch(String batch);
}