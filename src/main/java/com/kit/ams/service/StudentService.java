package com.kit.ams.service;

import com.kit.ams.model.Student;
import com.kit.ams.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    // Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepo.findById(id);
    }

    // Create new student
    public Student createStudent(Student student) {
        return studentRepo.save(student);
    }

    // Update student
    public Optional<Student> updateStudent(Long id, Student updatedStudent) {
        return studentRepo.findById(id).map(student -> {
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setDepartment(updatedStudent.getDepartment());
            student.setYear(updatedStudent.getYear());
            return studentRepo.save(student);
        });
    }

    // Delete student
    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }

    // Find student by email
    public Student getStudentByEmail(String email) {
        return studentRepo.findByEmail(email);
    }

    // Optional: Find student by name
    public Student getStudentByName(String name) {
        return studentRepo.findByName(name);
    }
}