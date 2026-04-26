package com.eduflow.repository;

import com.eduflow.model.Task;
import com.eduflow.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStudent(Student student);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.student = ?1 AND t.status = 'verified'")
    long countVerifiedApplications(Student student);
}