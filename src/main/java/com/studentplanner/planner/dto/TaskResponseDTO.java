package com.studentplanner.planner.dto;

import java.time.LocalDate;

public class TaskResponseDTO {
    //Fields
    private Integer id;
    private String taskName;
    private String subject;
    private LocalDate dueDate;
    private boolean completed;
    private String priority;
    private Integer examId;

    //Default Constructor
    public TaskResponseDTO(){}

    //Parameterised Constructor
    public TaskResponseDTO(Integer id, String taskName, String subject, boolean completed, LocalDate dueDate, String priority,Integer examId){
        this.id = id;
        this.taskName = taskName;
        this.subject = subject;
        this.completed = completed;
        this.dueDate = dueDate;
        this.priority = priority;
        this.examId=examId;
    }

    //Getters
    public Integer getId(){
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
    public Integer getExamId(){
        return examId;
    }

    //Setters
    public void setId(Integer id){
        this.id=id;
    }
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
    public void setExamId(Integer examId){
        this.examId=examId;
    }
}
