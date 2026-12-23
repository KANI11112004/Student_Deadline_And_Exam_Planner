package com.studentplanner.planner.service;

import com.studentplanner.planner.dto.TaskRequestDTO;
import com.studentplanner.planner.dto.TaskResponseDTO;
import com.studentplanner.planner.exception.InvalidTaskException;
import com.studentplanner.planner.exception.TaskNotFoundException;
import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.TaskPriority;
import com.studentplanner.planner.model.User;
import com.studentplanner.planner.repository.ExamRepository;
import com.studentplanner.planner.repository.TaskRepository;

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
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private ExamRepository examRepository;

    @InjectMocks
    private TaskService taskService;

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
    void shouldAddTaskSuccessfully() {
        TaskRequestDTO request = new TaskRequestDTO(
                "Revise Spring Boot", "Java", LocalDate.now().plusDays(2), "HIGH", null);

        Task savedTask = new Task();
        savedTask.setId(10L);
        savedTask.setTaskName("Revise Spring Boot");
        savedTask.setSubject("Java");
        savedTask.setDueDate(LocalDate.now().plusDays(2));
        savedTask.setPriority(TaskPriority.HIGH);
        savedTask.setCompleted(false);
        savedTask.setUser(mockUser);

        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        TaskResponseDTO response = taskService.addTask(request);

        assertNotNull(response);
        assertEquals(10L, response.getId());
        assertEquals("Revise Spring Boot", response.getTaskName());
        assertFalse(response.isCompleted());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void shouldThrowExceptionWhenDueDateIsInPast() {
        TaskRequestDTO request = new TaskRequestDTO(
                "Old Task", "Math", LocalDate.now().minusDays(1), "LOW", null);

        assertThrows(InvalidTaskException.class, () -> taskService.addTask(request));
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void shouldGetTaskByIdSuccessfully() {
        Task task = new Task();
        task.setId(5L);
        task.setTaskName("DSA Practice");
        task.setPriority(TaskPriority.MEDIUM);
        task.setUser(mockUser);

        when(taskRepository.findByUserAndId(mockUser, 5L)).thenReturn(Optional.of(task));

        TaskResponseDTO response = taskService.getTaskById(5L);

        assertEquals(5L, response.getId());
        assertEquals("DSA Practice", response.getTaskName());
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        when(taskRepository.findByUserAndId(mockUser, 99L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.getTaskById(99L));
    }

    @Test
    void shouldMarkTaskAsCompleted() {
        Task task = new Task();
        task.setId(7L);
        task.setTaskName("Finish Project");
        task.setCompleted(false);
        task.setPriority(TaskPriority.HIGH);
        task.setUser(mockUser);

        when(taskRepository.findByUserAndId(mockUser, 7L)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponseDTO response = taskService.markAsCompleted(7L);

        assertTrue(response.isCompleted());
        verify(taskRepository, times(1)).save(task);
    }
}
