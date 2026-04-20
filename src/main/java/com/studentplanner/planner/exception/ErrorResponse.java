package com.studentplanner.planner.exception;


public class ErrorResponse {
    
    private String timestamp;
    private int status;
    private String message;

    public ErrorResponse(int status, String message){
        this.timestamp = java.time.LocalDateTime.now().toString();
        this.status=status;
        this.message=message;
    }

    public String getTimestamp(){
        return timestamp;
    }
    public int getStatus(){
        return status;
    }
    public String getMessage(){
        return message;
    }
}