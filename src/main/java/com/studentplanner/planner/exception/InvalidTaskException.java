package com.studentplanner.planner.exception;

public class InvalidTaskException extends RuntimeException{
    //Constructor
    public InvalidTaskException(String message){
        super(message);
    }
}
