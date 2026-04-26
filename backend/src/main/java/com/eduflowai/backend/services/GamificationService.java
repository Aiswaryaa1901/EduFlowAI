package com.eduflow.service;

import com.eduflow.model.Badge;
import com.eduflow.model.Student;
import com.eduflow.repository.BadgeRepository;
import com.eduflow.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GamificationService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private BadgeRepository badgeRepository;
    
    public void checkAndAwardBadges(Student student) {
        long verifiedCount = taskRepository.countVerifiedApplications(student);
        List<String> existingBadges = badgeRepository.findByStudent(student)
            .stream().map(Badge::getBadgeName).toList();
        
        if (verifiedCount >= 20 && !existingBadges.contains("Champion")) {
            awardBadge(student, "Champion");
        } else if (verifiedCount >= 10 && !existingBadges.contains("Achiever")) {
            awardBadge(student, "Achiever");
        } else if (verifiedCount >= 5 && !existingBadges.contains("Explorer")) {
            awardBadge(student, "Explorer");
        }
    }
    
    private void awardBadge(Student student, String badgeName) {
        Badge badge = new Badge();
        badge.setStudent(student);
        badge.setBadgeName(badgeName);
        badgeRepository.save(badge);
    }
}