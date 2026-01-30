package com.studentplanner.planner.exception;

public class TaskNotFoundException extends RuntimeException {
    //Constructor
    public TaskNotFoundException(String message){
        super(message);
    }
}
