// controller/AuthController.java
package com.eduflow.controller;

import com.eduflow.model.Student;
import com.eduflow.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Student student) {
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        student.setRole("STUDENT");
        Student savedStudent = studentRepository.save(student);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registration successful");
        response.put("studentId", savedStudent.getId());
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");
        
        return studentRepository.findByEmail(email)
            .filter(student -> student.getPassword().equals(password))
            .map(student -> {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Login successful");
                response.put("studentId", student.getId());
                response.put("name", student.getName());
                response.put("role", student.getRole());
                return ResponseEntity.ok(response);
            })
            .orElse(ResponseEntity.badRequest().body("Invalid credentials"));
    }
}