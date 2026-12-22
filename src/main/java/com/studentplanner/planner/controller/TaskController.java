package com.studentplanner.planner.controller;

import com.studentplanner.planner.dto.TaskRequestDTO;
import com.studentplanner.planner.dto.TaskResponseDTO;
import com.studentplanner.planner.model.TaskPriority;
import com.studentplanner.planner.service.TaskService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;



@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }

    //AddTask
    @PostMapping
    public TaskResponseDTO addTask(@RequestBody @Valid TaskRequestDTO request){
        return taskService.addTask(request);
    }

    //Get all tasks
    @GetMapping
    public Page<TaskResponseDTO> getTasks(@RequestParam(required = false)Boolean complete, 
    @RequestParam(required = false)TaskPriority priority,
    @ParameterObject @PageableDefault(size = 5) Pageable pageable){
        return taskService.getTasks(complete,priority,pageable);
    }

    //Get Task by Id
    @GetMapping("/{id}")
    public TaskResponseDTO getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id);
    }

    //Update Task
    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id, @RequestBody @Valid TaskRequestDTO updatedTask){
        return taskService.updateTask(id,updatedTask);
    }

    //Delete Task
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }

    //Mark as Completed
    @PatchMapping("/{id}/complete")
    public TaskResponseDTO markAsCompleted(@PathVariable Long id){
        return taskService.markAsCompleted(id);
    }

    //Change Priority
    @PatchMapping("/{id}/priority")
    public TaskResponseDTO changePriority(@PathVariable Long id, @RequestParam TaskPriority priority){
        return taskService.changePriority(id, priority);
    }

    //Get Overdue tasks
    @GetMapping("/overdue")
    public Page<TaskResponseDTO> getOverdueTasks(@ParameterObject @PageableDefault(size=5) Pageable pageable){
        return taskService.getOverdueTasks(pageable);
    }
}