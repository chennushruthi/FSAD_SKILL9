package chennu.com.studentexceptionapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import chennu.com.studentexceptionapi.entity.Student;
import chennu.com.studentexceptionapi.exception.InvalidInputException;
import chennu.com.studentexceptionapi.exception.StudentNotFoundException;
import chennu.com.studentexceptionapi.repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (Exception e) {
            throw new InvalidInputException("Invalid ID format. Please enter a number.");
        }

        return repo.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + studentId));
    }
}