package com.studentplanner.planner.model;
import jakarta.persistence.*;


import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String examSubject;
    private String examType;
    private LocalDate dueExamDate;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "exam", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Task> tasks = new ArrayList<>();


    //Default Constructor
    public Exam(){
    }

    //Parameterised Constructor
    public Exam(Long id, String examSubject, String examType, LocalDate dueExamDate){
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
    public void setUser(User user){
        this.user = user;
    }

    @Override
    public String toString(){
        return "Id: "+id+
               ", Exam Subject: "+examSubject+
               ", Exam Type: "+examType+
               ", Exam Date: "+dueExamDate;
    }


}
