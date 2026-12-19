package com.studentplanner.planner.exception;

import lombok.Getter;

@Getter
public class ErrorResponse {
    
    private String timestamp;
    private int status;
    private String message;

    public ErrorResponse(int status, String message){
        this.timestamp = java.time.LocalDateTime.now().toString();
        this.status=status;
        this.message=message;
    }
}