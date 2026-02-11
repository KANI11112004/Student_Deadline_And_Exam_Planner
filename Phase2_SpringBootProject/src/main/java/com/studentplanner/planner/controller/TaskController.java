package com.studentplanner.planner.controller;

import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.TaskPriority;
import com.studentplanner.planner.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }

    //AddTask
    @PostMapping
    public Task addTask(@RequestBody Task task){
        return taskService.addTask(task);
    }

    //Get all tasks
    @GetMapping
    public List<Task> getAllTasks(@RequestParam(required=false)String sort){
        return taskService.getAllTasks(sort);
    }

    //Get Task by Id
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable int id){
        return taskService.getTastById(id);
    }

    //Update Task
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable int id, @RequestBody Task updatedTask){
        return taskService.updateTask(id,updatedTask);
    }

    //Delete Task
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable int id){
        taskService.deleteTask(id);
    }

    //Mark as Completed
    @PatchMapping("/{id}/complete")
    public Task markAsCompleted(@PathVariable int id){
        return taskService.markAsCompleted(id);
    }

    //Change Priority
    @PatchMapping("/{id}/priority")
    public Task changePriority(@PathVariable int id, @RequestParam TaskPriority priority){
        return taskService.changePriority(id, priority);
    }

    //Filter based on priority
    @GetMapping("/priority")
    public List<Task> filterByPriority(@RequestParam TaskPriority priority){
        return taskService.filterByPriority(priority);
    }

    //Filter based on completeness
    @GetMapping("/complete")
    public List<Task> filterByCompleteness(@RequestParam boolean complete){
        return taskService.filterByCompleteness(complete);
    }

    //Get Overdue tasks
    @GetMapping("/overdue")
    public List<Task> getOverdueTasks(){
        return taskService.getOverdueTasks();
    }
    
}