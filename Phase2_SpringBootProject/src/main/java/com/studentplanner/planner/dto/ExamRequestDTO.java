package com.studentplanner.planner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ExamRequestDTO {
    //Fields
    private Integer id;
    @NotBlank(message = "Exam subject cannot be blank.")
    private String examSubject;
    @NotBlank(message = "Exam type cannot be blank.")
    private String examType;
    @NotNull(message = "Due exam date is required.")
    private LocalDate dueExamDate;

    //Default Constructor
    public ExamRequestDTO(){}

    //Parameterized Constructor
    public ExamRequestDTO(Integer id, String examSubject, String examType, LocalDate dueExamDate){
        this.id=id;
        this.examSubject=examSubject;
        this.examType=examType;
        this.dueExamDate=dueExamDate;
    }

    //Getters
    public Integer getId(){
        return id;
    }
    public String getExamSubject(){
        return examSubject;
    }
    public String getExamType(){
        return examType;
    }
    public LocalDate getDueExamDate(){
        return dueExamDate;
    }

    //Setters
    public void setExamSubject(String newExamSubject){
        this.examSubject=newExamSubject;
    }
    public void setExamType(String newExamType){
        this.examType=newExamType;
    }
    public void setDueExamDate(LocalDate newDueExamDate){
        this.dueExamDate=newDueExamDate;
    }
}