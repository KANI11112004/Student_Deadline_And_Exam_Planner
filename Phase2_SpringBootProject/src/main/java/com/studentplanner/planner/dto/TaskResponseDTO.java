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
}