package model;

import java.time.LocalDate;

public class Exam {
    //Fields
    private int id;
    private String subject;
    private String examType;
    private LocalDate examDate;

    //Default Constructor
    public Exam(){}

    //Parameterized Constructor
    public Exam(int id,String subject, String examType, LocalDate examDate){
        this.id=id;
        this.subject = subject;
        this.examType = examType;
        this.examDate = examDate;
    }

    //Getters

    public String getSubject(){
        return subject;
    }
    public String getExamType(){
        return examType;
    }
    public LocalDate getExamDate(){
        return examDate;
    }
    public int getId(){
        return id;
    }

    //Setters

    public void setSubject(String newSubject){
        this.subject = newSubject;
    }
    public void setExamType(String newExamType){
        this.examType = newExamType;
    }
    public void setExamDate(LocalDate newExamDate){
        this.examDate = newExamDate;
    }

    @Override
    public String toString(){
        return "ID: "+ id+
               ", Subject: " + subject+
               ", ExamType: "+examType+
               ", ExamDate: "+examDate;
               
    }

}
