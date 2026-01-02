package model;

import java.time.LocalDate;

public class Task {
    //Fields
    private int id;
    private String taskName;
    private String subject;
    private LocalDate dueDate;
    private boolean isCompleted;

    //Default Constructor
    public Task(){
        this.isCompleted = false;
    }

    //Parammeterized Constructor
    public Task(int id, String taskName, String subject, LocalDate dueDate){
        this.id=id;
        this.taskName = taskName;
        this.subject = subject;
        this.dueDate = dueDate;
        this.isCompleted = false;
    }

    //Getters

    public String getTaskName(){
        return taskName;
    }
    public String getSubjectName(){
        return subject;
    }
    public LocalDate getDueDate(){
        return dueDate;
    }
    public boolean isCompleted(){
        return isCompleted;
    }
    public int getId(){
        return id;
    }

    //Setters

    public void setTaskName(String newname){
        this.taskName = newname;
    }
    public void setSubject(String newSub){
        this.subject = newSub;
    }
    public void setDueDate(LocalDate newDueDate){
        this.dueDate = newDueDate;
    }
    public void setCompleted(boolean Completed){
        this.isCompleted = Completed;
    }

    @Override
    public String toString(){
        return "ID: "+id+
               ", TaskName: " + taskName+
               ", Subject: " + subject+
               ", DueDate: " + dueDate+
               ", Status: " + (isCompleted? "Completed":"Pending");

    }


}
