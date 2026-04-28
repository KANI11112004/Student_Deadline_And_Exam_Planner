package com.studentplanner.planner.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String taskName;
    private String subject;
    private LocalDate dueDate;
    private boolean isCompleted;
    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "exam_id", nullable = true)
    private Exam exam;

    // Default Constructor
    public Task() {
        this.isCompleted = false;
    }

    // Parameterised Constructor
    public Task(Long id, String taskName, String subject, LocalDate dueDate, TaskPriority priority) {
        this.id = id;
        this.taskName = taskName;
        this.subject = subject;
        this.dueDate = dueDate;
        this.priority = priority;
        this.isCompleted = false;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public Exam getExam(){
        return exam;
    }
    public User getUser(){
        return user;
    }

    // Setters
    public void setId(Long id){
        this.id=id;
    }
    public void setTaskName(String newTaskName) {
        this.taskName = newTaskName;
    }

    public void setSubject(String newSubject) {
        this.subject = newSubject;
    }

    public void setDate(LocalDate newDate) {
        this.dueDate = newDate;
    }

    public void setPriority(TaskPriority newPriority) {
        this.priority = newPriority;
    }

    public void setCompleted(boolean Completed) {
        this.isCompleted = Completed;
    }
    public void setExam(Exam exam){
        this.exam=exam;
    }
    public void setUser(User user){
        this.user=user;
    }

    @Override
    public String toString() {
        return "Id: " + id +
                ", TaskName: " + taskName +
                ", Subject: " + subject +
                ", DueDate: " + dueDate +
                ", Status: " + (isCompleted ? "Completed" : "Pending");
    }

}