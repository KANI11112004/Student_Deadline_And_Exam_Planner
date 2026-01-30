package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;

import com.studentplanner.planner.exception.TaskNotFoundException;
import com.studentplanner.planner.model.Task;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

@Service
public class TaskService {
    //Collections and Id
    private List<Task> tasks;
    private int nextTaskId;

    //Default Constructor
    public TaskService(){
        tasks = new ArrayList<>();
        this.nextTaskId=1;

    }

    //Helper Method
    private void validateTask(Task task){
        if(task==null){
            throw new IllegalArgumentException("Task cannot be null.");
        }

        if(task.getTaskName()==null || task.getTaskName().trim().isEmpty()){
            throw new IllegalArgumentException("Task name is required.");
        }

        if(task.getSubject()==null || task.getSubject().trim().isEmpty()){
            throw new IllegalArgumentException("Subject is required.");
        }

        if(task.getDueDate()==null){
            throw new IllegalArgumentException("Due date is required.");
        }

        if(task.getDueDate().isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Due date cannot be in the past.");
        }
    }

    //Add Tasks
    public Task addTask(Task task){
        validateTask(task);
        Task taskWithId = new Task(nextTaskId,task.getTaskName(), task.getSubject(), task.getDueDate());
        nextTaskId++;
        tasks.add(taskWithId);
        return taskWithId;
    }
    //Read All Tasks
    public List<Task> getAllTasks(){
        return tasks;
    }
    //Read Task By Id
    public Task getTastById(int id){
        for(Task task: tasks){
            if(task.getId()==id){
                return task;
            }
        }
        throw new TaskNotFoundException("Task with id "+id+" not found.");
    }
    //Update Task
    public Task updateTask(int id, Task updatedTask){
        Task task = getTastById(id);
        validateTask(updatedTask);
    
        task.setTaskName(updatedTask.getTaskName());
        task.setSubject(updatedTask.getSubject());
        task.setDate(updatedTask.getDueDate());
        return task;
    }
    //Mark as Completed
    public boolean markAsCompleted(int id){
        Task task = getTastById(id);
        if(task==null){
            return false;
        }
        task.setCompleted(true);
        return true;
    }
    //Delete Task
    public String deleteTask(int id){
        Task task = getTastById(id);
        if(task==null){
            return "Task not found.";
        }
        tasks.remove(task);
        return "Task deleted successfully.";
    }
}