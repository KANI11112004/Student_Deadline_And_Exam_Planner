package com.studentplanner.planner.dto;

import java.time.LocalDate;

public class ExamResponseDTO {
    //Fields
    private Long id;
    private String examSubject;
    private String examType;
    private LocalDate dueExamDate;

    //Default Constructor
    public ExamResponseDTO(){}

    //Parameterized Constructor
    public ExamResponseDTO(Long id, String examSubject, String examType, LocalDate dueExamDate){
        this.id=id;
        this.examSubject=examSubject;
        this.examType=examType;
        this.dueExamDate=dueExamDate;
    }

    //Getters
    public Long getId(){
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
}
