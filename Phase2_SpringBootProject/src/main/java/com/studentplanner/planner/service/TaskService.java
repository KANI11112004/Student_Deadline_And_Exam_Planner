package com.studentplanner.planner.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentplanner.planner.exception.InvalidTaskException;
import com.studentplanner.planner.exception.TaskNotFoundException;
import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.TaskPriority;
import com.studentplanner.planner.repository.TaskRepository;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;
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
            throw new InvalidTaskException("Task cannot be null.");
        }

        if(task.getTaskName()==null || task.getTaskName().trim().isEmpty()){
            throw new InvalidTaskException("Task name is required.");
        }

        if(task.getSubject()==null || task.getSubject().trim().isEmpty()){
            throw new InvalidTaskException("Subject is required.");
        }

        if(task.getDueDate()==null){
            throw new InvalidTaskException("Due date is required.");
        }

        if(task.getDueDate().isBefore(LocalDate.now())){
            throw new InvalidTaskException("Due date cannot be in the past.");
        }

        if(task.getPriority()==null){
            task.setPriority(TaskPriority.MEDIUM);
        }
    }

    //Add Tasks
    public Task addTask(Task task){
        validateTask(task);
        return taskRepository.save(task);
    }
    //Read All Tasks
    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }
    //Read Task By Id
    public Task getTastById(Integer id){
        return taskRepository.findById(id).orElseThrow(()-> new TaskNotFoundException("Task with id "+id+" not found."));
    }
    //Update Task
    public Task updateTask(int id, Task updatedTask){
        Task task = getTastById(id);
        validateTask(updatedTask);
    
        task.setTaskName(updatedTask.getTaskName());
        task.setSubject(updatedTask.getSubject());
        task.setDate(updatedTask.getDueDate());
        task.setPriority(updatedTask.getPriority());
        return taskRepository.save(task);
    }
    //Mark as Completed
    public Task markAsCompleted(int id){
        Task task = getTastById(id);
        if(!task.isCompleted()){
            task.setCompleted(true);
        }
        return task;
    }
    //Delete Task
    public void deleteTask(int id){
        Task task = getTastById(id);
        taskRepository.delete(task);
    }

    //Change Priority
    public Task changePriority(int id, TaskPriority priority){
        Task task = getTastById(id);
        task.setPriority(priority);
        return task;
    }

    //Filter based on priority
    public List<Task> filterByPriority(TaskPriority priority){
        List<Task> filteredByPriority = new ArrayList<>();
        for(Task task: tasks){
            if(task.getPriority()==priority){
                filteredByPriority.add(task);
            }
        }
    return filteredByPriority;
    }

    //Filter based on completeness
    public List<Task> filterByCompleteness(boolean complete){
        List<Task> filterByCompleteness = new ArrayList<>();
        for(Task task: tasks){
            if(task.isCompleted()==complete){
                filterByCompleteness.add(task);
            }
        }
        return filterByCompleteness;
    }

    //Get Overdue Tasks
    public List<Task> getOverdueTasks(){
        List<Task> overdueTasks = new ArrayList<>();
        for(Task task:tasks){
            if(task.isCompleted()==false && task.getDueDate().isBefore(LocalDate.now())){
                overdueTasks.add(task);
            }
        }
        return overdueTasks;
    }
}