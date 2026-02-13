package com.studentplanner.planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentplanner.planner.model.Task;

public interface TaskRepository extends JpaRepository<Task,Integer>{
    
}
