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

    //Get Task by Id
    @GetMapping("/tasks/{id}")
    public Task getTaskById(@PathVariable int id){
        return plannerService.getTastById(id);
    }

    //Update Task
    @PutMapping("/tasks/{id}")
    public Task updateTask(@PathVariable int id, @RequestBody Task updatedTask){
        return plannerService.updateTask(id,updatedTask);
    }

    //Delete Task
    @DeleteMapping("/tasks/{id}")
    public String deleteTask(@PathVariable int id){
        return plannerService.deleteTask(id);
    }

}
