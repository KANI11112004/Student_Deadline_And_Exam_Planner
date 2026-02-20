package com.studentplanner.planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.TaskPriority;
import java.time.LocalDate;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Integer>{
    List<Task> findByIsCompleted(boolean complete);
    List<Task> findByPriority(TaskPriority priority);
    List<Task> findByIsCompletedAndPriority(boolean complete, TaskPriority priority);
    List<Task> findByIsCompletedFalseAndDueDateBefore(LocalDate dueDate);
}
