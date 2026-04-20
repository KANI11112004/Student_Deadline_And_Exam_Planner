package com.studentplanner.planner.exception;

public class UserAreadyExistsException extends RuntimeException{
    public UserAreadyExistsException(String message){
        super(message);
    }    
}
