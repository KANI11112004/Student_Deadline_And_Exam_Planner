package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.studentplanner.planner.repository.UserRepository;
import com.studentplanner.planner.dto.UserRequestDTO;
import com.studentplanner.planner.exception.UserAreadyExistsException;
import com.studentplanner.planner.model.Role;
import com.studentplanner.planner.model.User;

@Service
public class UserService {
    
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(UserRequestDTO userDto){

        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new UserAreadyExistsException("Email already registered.");
        }
        User user = new User();

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());

        //Encrypt password
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        //Default role
        user.setRole(Role.USER);

        userRepository.save(user);
    }
}
