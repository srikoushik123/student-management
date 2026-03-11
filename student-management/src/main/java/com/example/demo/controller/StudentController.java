package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * STEP 6 - CONTROLLER LAYER
 * 
 * @Controller → Marks this as an MVC Controller (returns HTML views via Thymeleaf)
 * 
 * Responsibilities:
 *   - Handle incoming HTTP requests (GET, POST)
 *   - Validate user input
 *   - Pass data to the View using Model
 *   - Delegate business logic to StudentService
 */
@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    /**
     * GET /
     * Home page - displays the registration form + student list
     */
    @GetMapping("/")
    public String viewHomePage(Model model) {
        // Add empty Student object for the form binding
        model.addAttribute("student", new Student());

        // Add all students to display in the table
        model.addAttribute("students", service.getAllStudents());

        return "index"; // → renders src/main/resources/templates/index.html
    }

    /**
     * POST /save
     * Saves a new student submitted from the registration form
     */
    @PostMapping("/save")
    public String saveStudent(
            @Valid @ModelAttribute Student student,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        // If validation errors exist (e.g., blank fields, invalid email)
        if (result.hasErrors()) {
            model.addAttribute("students", service.getAllStudents());
            return "index"; // Stay on the same page with error messages
        }

        try {
            service.saveStudent(student);
            redirectAttributes.addFlashAttribute("successMessage",
                "Student '" + student.getName() + "' registered successfully!");
        } catch (IllegalArgumentException e) {
            // Duplicate email error from service layer
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/"; // Redirect after POST (PRG Pattern)
    }

    /**
     * GET /delete/{id}
     * Deletes a student by their ID
     */
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        service.deleteStudent(id);
        redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully!");
        return "redirect:/";
    }

    // ---- REST API Endpoints ----
    // (As specified in the assignment: POST /api/students, GET /api/students)

    /**
     * POST /api/students
     * Creates a new student (REST API)
     */
    @PostMapping("/api/students")
    @ResponseBody
    public Student apiSaveStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    /**
     * GET /api/students
     * Returns all students as JSON (REST API)
     */
    @GetMapping("/api/students")
    @ResponseBody
    public java.util.List<Student> apiGetAllStudents() {
        return service.getAllStudents();
    }
}
