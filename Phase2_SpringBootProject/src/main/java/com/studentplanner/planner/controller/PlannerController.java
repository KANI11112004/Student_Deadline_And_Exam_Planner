package com.studentplanner.planner.controller;

import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.service.PlannerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PlannerController {
    private final PlannerService plannerService;

    public PlannerController(PlannerService plannerService){
        this.plannerService=plannerService;
    }

    //AddTask

    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task){
        return plannerService.addTask(task);
    }

    //Get all tasks
    
    @GetMapping("/tasks")
    public List<Task> getAllTasks(){
        return plannerService.getAllTasks();
    }
}
