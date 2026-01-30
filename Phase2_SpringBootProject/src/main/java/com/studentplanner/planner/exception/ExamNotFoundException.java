package com.studentplanner.planner.exception;

public class ExamNotFoundException extends RuntimeException{
    //Constructor
    public ExamNotFoundException(String message){
        super(message);
    }
}
