package com.studentplanner.planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.studentplanner.planner.model.Exam;


public interface ExamRepository extends JpaRepository<Exam,Integer>{
    
}
