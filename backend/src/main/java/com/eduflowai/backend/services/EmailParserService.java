// service/EmailParserService.java
package com.eduflow.service;

import com.eduflow.dto.EmailRequest;
import com.eduflow.model.Opportunity;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class EmailParserService {
    
    public Opportunity parseEmail(EmailRequest emailRequest) {
        Opportunity opportunity = new Opportunity();
        String content = emailRequest.getContent();
        
        // Extract title (assuming first line or after "Subject:")
        Pattern titlePattern = Pattern.compile("Subject:\\s*(.+?)(\\n|$)");
        Matcher titleMatcher = titlePattern.matcher(content);
        if (titleMatcher.find()) {
            opportunity.setTitle(titleMatcher.group(1));
        } else {
            opportunity.setTitle("Untitled Opportunity");
        }
        
        // Extract deadline
        Pattern deadlinePattern = Pattern.compile("deadline[:\\s]+(\\d{1,2}/\\d{1,2}/\\d{4})", Pattern.CASE_INSENSITIVE);
        Matcher deadlineMatcher = deadlinePattern.matcher(content);
        if (deadlineMatcher.find()) {
            LocalDate deadline = LocalDate.parse(deadlineMatcher.group(1), 
                DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            opportunity.setDeadline(deadline);
        } else {
            opportunity.setDeadline(LocalDate.now().plusDays(7));
        }
        
        // Extract registration link
        Pattern linkPattern = Pattern.compile("(https?://[^\\s]+)");
        Matcher linkMatcher = linkPattern.matcher(content);
        if (linkMatcher.find()) {
            opportunity.setLink(linkMatcher.group(1));
        } else {
            opportunity.setLink("#");
        }
        
        // Determine priority
        long daysUntilDeadline = LocalDate.now().until(opportunity.getDeadline()).getDays();
        if (daysUntilDeadline < 3) {
            opportunity.setPriority("HIGH");
        } else if (daysUntilDeadline <= 7) {
            opportunity.setPriority("MEDIUM");
        } else {
            opportunity.setPriority("LOW");
        }
        
        opportunity.setCategory("Hackathon");
        
        return opportunity;
    }
}