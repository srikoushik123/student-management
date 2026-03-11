package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * STEP 4 - REPOSITORY LAYER
 * 
 * No implementation needed! 
 * JpaRepository provides all CRUD operations automatically:
 *   - save()       → INSERT / UPDATE
 *   - findById()   → SELECT by ID
 *   - findAll()    → SELECT all
 *   - deleteById() → DELETE by ID
 * 
 * JpaRepository<Student, Long>:
 *   - Student → the Entity type
 *   - Long    → the type of the primary key (id)
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Custom query: Find student by email (for duplicate check)
    Optional<Student> findByEmail(String email);

    // Custom query: Find all students enrolled in a specific course
    List<Student> findByCourse(String course);
}

