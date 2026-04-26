package com.eduflow.controller;

import com.eduflow.model.Student;
import com.eduflow.model.Task;
import com.eduflow.repository.StudentRepository;
import com.eduflow.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private TaskRepository taskRepository;
    
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboardStats() {
        List<Student> allStudents = studentRepository.findAll();
        List<Task> allTasks = taskRepository.findAll();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", allStudents.size());
        stats.put("totalApplications", allTasks.size());
        stats.put("verifiedApplications", allTasks.stream().filter(t -> "verified".equals(t.getStatus())).count());
        
        // Applications per student
        Map<Long, Long> applicationsPerStudent = allTasks.stream()
            .collect(Collectors.groupingBy(t -> t.getStudent().getId(), Collectors.counting()));
        stats.put("applicationsPerStudent", applicationsPerStudent);
        
        // Department distribution
        Map<String, Long> departmentDistribution = allStudents.stream()
            .collect(Collectors.groupingBy(Student::getDepartment, Collectors.counting()));
        stats.put("departmentDistribution", departmentDistribution);
        
        return ResponseEntity.ok(stats);
    }
}