package com.studentplanner.planner.model;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String examSubject;
    private String examType;
    private LocalDate dueExamDate;

    //Default Constructor
    public Exam(){
    }

    //Parameterised Constructor
    public Exam(Integer id, String examSubject, String examType, LocalDate dueExamDate){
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
    public void setExamSubject(String newSubject){
        this.examSubject=newSubject;
    }
    public void setExamType(String newType){
        this.examType=newType;
    }
    public void setDueExamDate(LocalDate newExamDate){
        this.dueExamDate=newExamDate;
    }

    @Override
    public String toString(){
        return "Id: "+id+
               ", Exam Subject: "+examSubject+
               ", Exam Type: "+examType+
               ", Exam Date: "+dueExamDate;
    }


}
