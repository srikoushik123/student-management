package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * STEP 5 - SERVICE LAYER
 * 
 * @Service → Marks this as a Spring-managed service bean.
 * 
 * This layer contains all BUSINESS LOGIC:
 *   - Validates data before saving
 *   - Prevents duplicate email registration
 *   - Acts as a bridge between Controller and Repository
 */
@Service
public class StudentService {

    // Injected via Constructor (best practice over @Autowired)
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieve all students from the database.
     */
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    /**
     * Retrieve a single student by their ID.
     */
    public Optional<Student> getStudentById(Long id) {
        return repository.findById(id);
    }

    /**
     * Retrieve all students in a specific course.
     */
    public List<Student> getStudentsByCourse(String course) {
        return repository.findByCourse(course);
    }

    /**
     * Save a new student.
     * Business Rule: Duplicate email is NOT allowed.
     * 
     * @throws IllegalArgumentException if email already exists
     */
    public Student saveStudent(Student student) {
        // Check for duplicate email
        Optional<Student> existing = repository.findByEmail(student.getEmail());
        if (existing.isPresent()) {
            throw new IllegalArgumentException(
                "A student with email '" + student.getEmail() + "' is already registered!"
            );
        }
        return repository.save(student);
    }

    /**
     * Delete a student by ID.
     */
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
