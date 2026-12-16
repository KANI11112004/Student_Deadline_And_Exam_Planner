package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.studentplanner.planner.dto.TaskRequestDTO;
import com.studentplanner.planner.dto.TaskResponseDTO;
import com.studentplanner.planner.exception.ExamNotFoundException;
import com.studentplanner.planner.exception.InvalidTaskException;
import com.studentplanner.planner.exception.TaskNotFoundException;

import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.User;
import com.studentplanner.planner.model.TaskPriority;

import com.studentplanner.planner.repository.ExamRepository;
import com.studentplanner.planner.repository.TaskRepository;

import java.time.LocalDate;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ExamRepository examRepository;

    //Constructor Injection
    public TaskService(TaskRepository taskRepository, ExamRepository examRepository){
        this.taskRepository=taskRepository;
        this.examRepository=examRepository;
    }

    private Task convertToEntity(TaskRequestDTO request){
        Task task = new Task();
            task.setTaskName(request.getTaskName());
            task.setSubject(request.getSubject());
            task.setDueDate(request.getDueDate());
            task.setPriority(TaskPriority.valueOf(request.getPriority()));
            task.setCompleted(false);
            return task;
    }

    private TaskResponseDTO convertToDTO(Task task){
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTaskName(task.getTaskName());
        dto.setSubject(task.getSubject());
        dto.setDueDate(task.getDueDate());
        dto.setCompleted(task.isCompleted());
        dto.setPriority(task.getPriority().name());

        if(task.getExam()!=null){
            dto.setExamId(task.getExam().getId());
        }
        return dto;
    }

    // Helper Methods
    private void validateTask(Task task) {

        if (task.getDueDate().isBefore(LocalDate.now())) {
            throw new InvalidTaskException("Due date cannot be in the past.");
        }
    }

    private User getCurrentUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (User)authentication.getPrincipal();
    }

    //Add Task
    @Transactional
    public TaskResponseDTO addTask(TaskRequestDTO request){
        Task task = convertToEntity(request);
        validateTask(task);

        User user = getCurrentUser();
        task.setUser(user);
        
        if(request.getExamId()!=null){
            Exam exam = examRepository.findByUserAndId(user, request.getExamId()).orElseThrow(()->new ExamNotFoundException("Exam Not Found."));
            task.setExam(exam);
        }

        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }

    // Read All Tasks
    public Page<TaskResponseDTO> getTasks(Boolean complete, TaskPriority priority,Pageable pageable) {
        User user = getCurrentUser();
        Page<Task> taskPage;
        
        //Applying filtering
        if (complete != null && priority != null) {
            taskPage = taskRepository.findByUserAndIsCompletedAndPriority(user,complete, priority,pageable);
        }
        else if (complete != null) {
            taskPage = taskRepository.findByUserAndIsCompleted(user,complete,pageable);
        }
        else if (priority != null) {
            taskPage =  taskRepository.findByUserAndPriority(user,priority,pageable);
        }else{
            taskPage =  taskRepository.findByUser(user,pageable);
        }

        return taskPage.map(this::convertToDTO);
    }

    // Read Task By Id
    public TaskResponseDTO getTaskById(Long id) {
        User user = getCurrentUser();
        Task task = taskRepository.findByUserAndId(user,id)
                .orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " not found."));
        
        return convertToDTO(task);        
    }

    // Update Task
    @Transactional
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO updatedTask) {
        User user = getCurrentUser();
        Task task = taskRepository.findByUserAndId(user,id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        
        task.setTaskName(updatedTask.getTaskName());
        task.setSubject(updatedTask.getSubject());
        task.setDueDate(updatedTask.getDueDate());
        task.setPriority(TaskPriority.valueOf(updatedTask.getPriority()));

        validateTask(task);
        if(updatedTask.getExamId()!=null){
            Exam exam = examRepository.findByUserAndId(user, updatedTask.getExamId()).orElseThrow(()->new ExamNotFoundException("Exam not found."));
            task.setExam(exam);
        }else{
            task.setExam(null);
        }

        Task updatedEntity = taskRepository.save(task);
        return convertToDTO(updatedEntity);
    }

    // Delete Task
    @Transactional
    public void deleteTask(Long id) {
        User user = getCurrentUser();
        Task task = taskRepository.findByUserAndId(user,id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        taskRepository.delete(task);
    }

    // Mark as Completed
    @Transactional
    public TaskResponseDTO markAsCompleted(Long id) {
        User user = getCurrentUser();
        Task task = taskRepository.findByUserAndId(user,id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        if (!task.isCompleted()) {
            task.setCompleted(true);
            Task markedTask = taskRepository.save(task);
            return convertToDTO(markedTask);
        }
        return convertToDTO(task);
    }

    // Change Priority
    @Transactional
    public TaskResponseDTO changePriority(Long id, TaskPriority priority) {
        User user = getCurrentUser();
        Task task = taskRepository.findByUserAndId(user,id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        task.setPriority(priority);
        Task prioritySetTask = taskRepository.save(task);
        return convertToDTO(prioritySetTask);
    }

    // Get Overdue Tasks
    public Page<TaskResponseDTO> getOverdueTasks(Pageable pageable) {
        User user = getCurrentUser();
        Page<Task> tasks = taskRepository.findByUserAndIsCompletedFalseAndDueDateBefore(user,LocalDate.now(),pageable);
        return tasks.map(this::convertToDTO);
    }
}