package com.studentplanner.planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.User;
import com.studentplanner.planner.model.TaskPriority;
import java.time.LocalDate;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task,Integer>{
    Page<Task> findByUserAndIsCompleted(User user,boolean complete, Pageable pageable);
    Page<Task> findByUserAndPriority(User user,TaskPriority priority,Pageable pageable);
    Page<Task> findByUserAndIsCompletedAndPriority(User user,boolean complete, TaskPriority priority,Pageable pageable);
    List<Task> findByUserAndIsCompletedFalseAndDueDateBefore(User user,LocalDate dueDate);
    Page<Task> findByUser(User user, Pageable pageable);
    Optional<Task> findByUserAndId(User user, Integer id); 
}
