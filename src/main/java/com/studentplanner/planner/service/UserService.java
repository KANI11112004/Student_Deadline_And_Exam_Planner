package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.studentplanner.planner.repository.UserRepository;

import jakarta.transaction.Transactional;

import com.studentplanner.planner.dto.UserRequestDTO;
import com.studentplanner.planner.dto.LoginRequestDTO;
import com.studentplanner.planner.exception.UserAlreadyExistsException;
import com.studentplanner.planner.exception.InvalidCredentialsException;
import com.studentplanner.planner.model.User;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public void registerUser(UserRequestDTO userDto){

        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new UserAlreadyExistsException("Email already registered.");
        }
        User user = new User();

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());

        //Encrypt password
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        userRepository.save(user);
    }

    public String loginUser(LoginRequestDTO dto){
        //Find user by email
        User user = userRepository.findByEmail(dto.getEmail()).orElseThrow(()-> new InvalidCredentialsException("Invalid email or password"));
        
        //Match password
        if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return token;
    }
}
