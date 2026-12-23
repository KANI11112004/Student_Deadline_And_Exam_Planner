package com.studentplanner.planner.service;

import com.studentplanner.planner.dto.ExamRequestDTO;
import com.studentplanner.planner.dto.ExamResponseDTO;
import com.studentplanner.planner.exception.ExamNotFoundException;
import com.studentplanner.planner.exception.InvalidExamException;
import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.model.User;
import com.studentplanner.planner.repository.ExamRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExamServiceTest {

    @Mock
    private ExamRepository examRepository;

    @InjectMocks
    private ExamService examService;

    private User mockUser;

    @BeforeEach
    void setUp() {
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setName("Riya");
        mockUser.setEmail("riya@example.com");

        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(mockUser, null, new ArrayList<>());
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void shouldAddExamSuccessfully() {
        ExamRequestDTO request = new ExamRequestDTO("Operating Systems", "Midterm", LocalDate.now().plusDays(5));

        Exam savedExam = new Exam();
        savedExam.setId(1L);
        savedExam.setExamSubject("Operating Systems");
        savedExam.setExamType("Midterm");
        savedExam.setDueExamDate(LocalDate.now().plusDays(5));
        savedExam.setUser(mockUser);

        when(examRepository.save(any(Exam.class))).thenReturn(savedExam);

        ExamResponseDTO response = examService.addExam(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Operating Systems", response.getExamSubject());
        verify(examRepository, times(1)).save(any(Exam.class));
    }

    @Test
    void shouldThrowExceptionWhenExamDateIsInPast() {
        ExamRequestDTO request = new ExamRequestDTO("DBMS", "Final", LocalDate.now().minusDays(2));

        assertThrows(InvalidExamException.class, () -> examService.addExam(request));
        verify(examRepository, never()).save(any(Exam.class));
    }

    @Test
    void shouldThrowExceptionWhenExamNotFound() {
        when(examRepository.findByUserAndId(mockUser, 42L)).thenReturn(Optional.empty());

        assertThrows(ExamNotFoundException.class, () -> examService.getExamById(42L));
    }
}
