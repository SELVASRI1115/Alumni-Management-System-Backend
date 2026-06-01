package com.kit.ams.repository;

import com.kit.ams.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by email
    Student findByEmail(String email);

    // Optional: Find student by name
    Student findByName(String name);
}