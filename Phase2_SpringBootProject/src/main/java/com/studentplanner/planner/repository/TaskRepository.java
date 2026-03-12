package com.studentplanner.planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.TaskPriority;
import java.time.LocalDate;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Integer>{
    Page<Task> findByIsCompleted(boolean complete, Pageable pageable);
    Page<Task> findByPriority(TaskPriority priority,Pageable pageable);
    Page<Task> findByIsCompletedAndPriority(boolean complete, TaskPriority priority,Pageable pageable);
    List<Task> findByIsCompletedFalseAndDueDateBefore(LocalDate dueDate);
}
