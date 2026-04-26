// controller/OpportunityController.java
package com.eduflow.controller;

import com.eduflow.dto.EmailRequest;
import com.eduflow.model.Opportunity;
import com.eduflow.model.Student;
import com.eduflow.model.Task;
import com.eduflow.repository.OpportunityRepository;
import com.eduflow.repository.StudentRepository;
import com.eduflow.repository.TaskRepository;
import com.eduflow.service.EmailParserService;
import com.eduflow.service.PriorityEngineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/opportunities")
@CrossOrigin(origins = "http://localhost:3000")
public class OpportunityController {
    
    @Autowired
    private OpportunityRepository opportunityRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private EmailParserService emailParserService;
    
    @Autowired
    private PriorityEngineService priorityEngineService;
    
    @GetMapping
    public ResponseEntity<?> getOpportunities(@RequestParam(required = false) Long studentId) {
        List<Opportunity> opportunities = opportunityRepository.findActiveOpportunities();
        
        if (studentId != null) {
            Student student = studentRepository.findById(studentId).orElse(null);
            if (student != null) {
                // Filter opportunities based on student interests and skills
                opportunities = opportunities.stream()
                    .filter(opp -> isRelevantForStudent(opp, student))
                    .collect(Collectors.toList());
            }
        }
        
        return ResponseEntity.ok(opportunities);
    }
    
    @PostMapping("/create-from-email")
    public ResponseEntity<?> createFromEmail(@RequestBody EmailRequest emailRequest) {
        Opportunity opportunity = emailParserService.parseEmail(emailRequest);
        Opportunity savedOpportunity = opportunityRepository.save(opportunity);
        return ResponseEntity.ok(savedOpportunity);
    }
    
    @PostMapping
    public ResponseEntity<?> createOpportunity(@RequestBody Opportunity opportunity) {
        opportunity.setPriority(priorityEngineService.calculatePriority(opportunity));
        Opportunity saved = opportunityRepository.save(opportunity);
        return ResponseEntity.ok(saved);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getOpportunity(@PathVariable Long id) {
        return opportunityRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    private boolean isRelevantForStudent(Opportunity opp, Student student) {
        // Simple filtering logic - can be enhanced
        String title = opp.getTitle().toLowerCase();
        for (String interest : student.getInterests()) {
            if (title.contains(interest.toLowerCase())) {
                return true;
            }
        }
        for (String skill : student.getSkills()) {
            if (title.contains(skill.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}