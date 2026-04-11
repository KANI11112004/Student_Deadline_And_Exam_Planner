package com.studentplanner.planner.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;


public class UserRequestDTO {
    //Fields
    @NotBlank(message = "Name cannot be empty.")
    private String name;
    @Email(message = "Invalid email format.")
    private String email;
    
    @NotBlank(message = "Password cannot be empty.")
    @Size(min=5,message = "Password must be atleast five characters.")
    private String password;

    //Default Constructor
    public UserRequestDTO(){}

    //Parameterized Constructor
    public UserRequestDTO(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    //Getters
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }

    //Setters
    public void setName(String newName){
        this.name = newName;
    }
    public void setEmail(String newEmail){
        this.email = newEmail;
    }
    public void setPassword(String newPassword){
        this.password = newPassword;
    }


}
