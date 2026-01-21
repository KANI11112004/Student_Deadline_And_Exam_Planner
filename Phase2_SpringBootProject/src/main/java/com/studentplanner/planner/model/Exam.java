package com.studentplanner.planner.model;

import java.time.LocalDate;

public class Exam {
    //Fields
    private int id;
    private String examSubject;
    private String examType;
    private LocalDate dueExamDate;

    //Default Constructor
    public Exam(){
    }

    //Parameterised Constructor
    public Exam(int id, String examSubject, String examType, LocalDate dueExamDate){
        this.id=id;
        this.examSubject=examSubject;
        this.examType=examType;
        this.dueExamDate=dueExamDate;
    }

    //Getters
    public int getId(){
        return id;
    }
    public String getExamSubject(){
        return examSubject;
    }
    public String getExamType(){
        return examType;
    }
    public LocalDate getExamDate(){
        return dueExamDate;
    }

    //Setters
    public void setExamSubject(String newSubject){
        this.examSubject=newSubject;
    }
    public void setExamType(String newType){
        this.examType=newType;
    }
    public void setExamDate(LocalDate newExamDate){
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
