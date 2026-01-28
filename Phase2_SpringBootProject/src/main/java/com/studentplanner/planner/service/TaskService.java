package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;

import com.studentplanner.planner.model.Task;
import java.util.List;
import java.util.ArrayList;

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

    //Add Tasks
    public Task addTask(Task task){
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
        return null;
    }
    //Update Task
    public Task updateTask(int id, Task updatedTask){
        Task task = getTastById(id);
    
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