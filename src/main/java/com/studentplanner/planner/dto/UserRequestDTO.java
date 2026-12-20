package com.studentplanner.planner.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserRequestDTO {
    //Fields
    @NotBlank(message = "Name cannot be empty.")
    private String name;
    @Email(message = "Invalid email format.")
    @NotBlank(message = "Email cannot be empty.")
    private String email;
    
    @NotBlank(message = "Password cannot be empty.")
    @Size(min=5,message = "Password must be atleast five characters.")
    private String password;
}
