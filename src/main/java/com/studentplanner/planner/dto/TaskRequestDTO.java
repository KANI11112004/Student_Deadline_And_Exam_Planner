package com.studentplanner.planner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class TaskRequestDTO {

    //Fields
    private Long id;
    @NotBlank(message = "Task name cannot be empty.")
    private String taskName;
    @NotBlank(message = "Subject cannot be empty.")
    private String subject;
    @NotNull(message = "Due date is required.")
    private LocalDate dueDate;
    private boolean completed;
    @NotBlank(message = "Priority cannot be empty.")
    private String priority;
    private Long examId;

    //Default Constructor
    public TaskRequestDTO(){}

    //Parameterised Constructor
    public TaskRequestDTO(Long id, String taskName, String subject, boolean completed, LocalDate dueDate, String priority,Long examId){
        this.id = id;
        this.taskName = taskName;
        this.subject = subject;
        this.completed = completed;
        this.dueDate = dueDate;
        this.priority = priority;
        this.examId=examId;
    }

    //Getters
    public Long getId(){
        return id;
    }
    public String getTaskName(){
        return taskName;
    }
    public String getSubject(){
        return subject;
    }
    public LocalDate getDueDate(){
        return dueDate;
    }
    public boolean isCompleted(){
        return completed;
    }
    public String getPriority(){
        return priority;
    }
    public Long getExamId(){
        return examId;
    }

    //Setters
    public void setTaskName(String newTaskName){
        this.taskName = newTaskName;
    }
    public void setSubject(String newSubject){
        this.subject=newSubject;
    }
    public void setDueDate(LocalDate newDueDate){
        this.dueDate=newDueDate;
    }
    public void setCompleted(boolean completed){
        this.completed=completed;
    }
    public void setPriority(String newPriority){
        this.priority=newPriority;
    }
    public void setExamId(Long examId){
        this.examId=examId;
    }
}
