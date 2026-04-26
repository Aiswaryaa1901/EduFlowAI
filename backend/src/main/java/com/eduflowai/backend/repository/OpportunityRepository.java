package com.eduflow.repository;

import com.eduflow.model.Opportunity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface OpportunityRepository extends JpaRepository<Opportunity, Long> {
    @Query("SELECT o FROM Opportunity o WHERE o.deadline >= CURRENT_DATE")
    List<Opportunity> findActiveOpportunities();
}