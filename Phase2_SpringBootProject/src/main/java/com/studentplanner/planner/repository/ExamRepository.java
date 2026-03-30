package com.studentplanner.planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.model.User;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface ExamRepository extends JpaRepository<Exam,Integer>{
    Page<Exam> findByUser(User user,Pageable pageable);
    Optional<Exam> findByUserAndId(User user, Integer id);
}
