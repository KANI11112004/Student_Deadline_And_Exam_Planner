package com.studentplanner.planner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public class LoginRequestDTO {
    //Fields
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email cannot be empty")
    private String email;

    @NotBlank(message = "Password cannot be empty")
    private String password;

    //Constructors
    public LoginRequestDTO(){}

    public LoginRequestDTO(String email, String password){
        this.email = email;
        this.password = password;
    }

    //Getters and Setters
    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }

    public void setEmail(String email){
        this.email = email;
    }
    public void setPassword(String password){
        this.password = password;
    }

}