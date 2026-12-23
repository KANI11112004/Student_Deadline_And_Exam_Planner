package com.studentplanner.planner.service;

import com.studentplanner.planner.dto.LoginRequestDTO;
import com.studentplanner.planner.dto.UserRequestDTO;
import com.studentplanner.planner.exception.InvalidCredentialsException;
import com.studentplanner.planner.exception.UserAlreadyExistsException;
import com.studentplanner.planner.model.User;
import com.studentplanner.planner.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldRegisterUserSuccessfully() {
        UserRequestDTO request = new UserRequestDTO("Riya", "riya@example.com", "secret123");
        when(userRepository.existsByEmail("riya@example.com")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("hashed_secret");

        userService.registerUser(request);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {
        UserRequestDTO request = new UserRequestDTO("Riya", "riya@example.com", "secret123");
        when(userRepository.existsByEmail("riya@example.com")).thenReturn(true);

        assertThrows(UserAlreadyExistsException.class, () -> userService.registerUser(request));
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldLoginAndReturnJwtToken() {
        LoginRequestDTO request = new LoginRequestDTO("riya@example.com", "secret123");
        User user = new User();
        user.setEmail("riya@example.com");
        user.setPassword("hashed_secret");

        when(userRepository.findByEmail("riya@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("secret123", "hashed_secret")).thenReturn(true);
        when(jwtService.generateToken("riya@example.com")).thenReturn("mock.jwt.token");

        String token = userService.loginUser(request);

        assertEquals("mock.jwt.token", token);
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsWrong() {
        LoginRequestDTO request = new LoginRequestDTO("riya@example.com", "wrongpass");
        User user = new User();
        user.setEmail("riya@example.com");
        user.setPassword("hashed_secret");

        when(userRepository.findByEmail("riya@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongpass", "hashed_secret")).thenReturn(false);

        assertThrows(InvalidCredentialsException.class, () -> userService.loginUser(request));
    }
}
