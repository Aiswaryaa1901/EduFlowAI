package com.eduflow.service;

import com.eduflow.model.Opportunity;
import com.eduflow.model.Task;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class PriorityEngineService {
    
    public String calculatePriority(Opportunity opportunity) {
        long daysUntilDeadline = LocalDate.now().until(opportunity.getDeadline()).getDays();
        
        if (daysUntilDeadline < 3) {
            return "HIGH";
        } else if (daysUntilDeadline <= 7) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }
    
    public boolean needsReminder(Task task) {
        if (task.getOpportunity() == null) return false;
        
        long daysUntilDeadline = LocalDate.now().until(task.getOpportunity().getDeadline()).getDays();
        
        return daysUntilDeadline == 2 || daysUntilDeadline == 1 || daysUntilDeadline == 0;
    }
}