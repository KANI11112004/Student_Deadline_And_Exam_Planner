package com.studentplanner.planner.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.studentplanner.planner.service.UserService;
import com.studentplanner.planner.dto.LoginRequestDTO;
import com.studentplanner.planner.dto.UserRequestDTO;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/signup")
    public String register(@Valid @RequestBody UserRequestDTO userdDto){
        userService.registerUser(userdDto);
        return "User registered successfully.";
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequestDTO loginDto){
        return ResponseEntity.ok(userService.loginUser(loginDto));
    }
}
