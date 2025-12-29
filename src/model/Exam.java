package model;

import java.time.LocalDate;

public class Exam {
    //Fields
    private String subject;
    private String examType;
    private LocalDate examDate;

    //Default Constructor
    public Exam(){}

    //Parameterized Constructor
    public Exam(String subject, String examType, LocalDate examDate){
        this.subject = subject;
        this.examType = examType;
        this.examDate = examDate;
    }

    //Getters

    public String getExamSubject(){
        return subject;
    }
    public String getExamType(){
        return examType;
    }
    public LocalDate getExamDate(){
        return examDate;
    }

    //Setters

    public void setExamSubject(String newSubject){
        this.subject = newSubject;
    }
    public void setExamType(String newExamType){
        this.examType = newExamType;
    }
    public void setExamDate(LocalDate newExamDate){
        this.examDate = newExamDate;
    }

}
