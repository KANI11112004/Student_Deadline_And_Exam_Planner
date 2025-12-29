package model;

import java.time.LocalDate;

public class Task {
    //Fields
    private String taskName;
    private String Subject;
    private LocalDate dueDate;
    private boolean isCompleted;

    //Default Constructor
    public Task(){
        this.isCompleted = false;
    }

    //Parammeterized Constructor
    public Task(String taskName, String Subject, LocalDate duDate){
        this.taskName = taskName;
        this.Subject = Subject;
        this.dueDate = dueDate;
        this.isCompleted = false;
    }

    //Getters

    public String getTaskName(){
        return taskName;
    }
    public String getSubjectName(){
        return Subject;
    }
    public LocalDate getDueDate(){
        return dueDate;
    }
    public boolean isCompleted(){
        return isCompleted;
    }

    //Setters

    public void setTaskName(String newname){
        if(newname==null || newname.trim().isEmpty()){
            System.out.println("Task name cannot be empty.");
            return;
        }
        this.taskName = newname;
    }
    public void setSubject(String newSub){
        if(newSub==null || newSub.trim().isEmpty()){
            System.out.println("Task name cannot be empty.");
            return;
        }
        this.Subject = newSub;
    }
    public void setDueDate(LocalDate newDueDate){
        this.dueDate = newDueDate;
    }
    public void setCompleted(boolean Completed){
        this.isCompleted = Completed;
    }


}
