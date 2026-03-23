package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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
import com.studentplanner.planner.repository.UserRepository;

import java.util.List;
import java.time.LocalDate;

@Service
public class TaskService {

    private TaskRepository taskRepository;
    private ExamRepository examRepository;
    private UserRepository userRepository;

    //Constructor Injection
    public TaskService(TaskRepository taskRepository, ExamRepository examRepository, UserRepository userRepository){
        this.taskRepository=taskRepository;
        this.examRepository=examRepository;
        this.userRepository=userRepository;
    }

    private Task convertToEntity(TaskRequestDTO request){
        Task task = new Task();
            task.setTaskName(request.getTaskName());
            task.setSubject(request.getSubject());
            task.setDate(request.getDueDate());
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

    // Helper Method
    private void validateTask(Task task) {

        if (task.getDueDate().isBefore(LocalDate.now())) {
            throw new InvalidTaskException("Due date cannot be in the past.");
        }
    }

    //Add Task
    public TaskResponseDTO addTask(TaskRequestDTO request){
        Task task = convertToEntity(request);
        validateTask(task);

        User user = userRepository.findById(2L).orElseThrow(()->new RuntimeException("User not found."));
        task.setUser(user);
        
        if(request.getExamId()!=null){
            Exam exam = examRepository.findById(request.getExamId()).orElseThrow(()->new ExamNotFoundException("Exam Not Found."));
            task.setExam(exam);
        }

        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }

    // Read All Tasks
    public Page<TaskResponseDTO> getTasks(Boolean complete, TaskPriority priority,Pageable pageable) {
        Page<Task> taskPage;
        
        //Applying filtering
        if (complete != null && priority != null) {
            taskPage = taskRepository.findByIsCompletedAndPriority(complete, priority,pageable);
        }
        else if (complete != null) {
            taskPage = taskRepository.findByIsCompleted(complete,pageable);
        }
        else if (priority != null) {
            taskPage =  taskRepository.findByPriority(priority,pageable);
        }else{
            taskPage =  taskRepository.findAll(pageable);
        }

        return taskPage.map(this::convertToDTO);
    }

    // Read Task By Id
    public TaskResponseDTO getTaskById(Integer id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " not found."));
        return convertToDTO(task);        
    }

    // Update Task
    public TaskResponseDTO updateTask(int id, TaskRequestDTO updatedTask) {
        Task task = taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        
        task.setTaskName(updatedTask.getTaskName());
        task.setSubject(updatedTask.getSubject());
        task.setDate(updatedTask.getDueDate());
        task.setPriority(TaskPriority.valueOf(updatedTask.getPriority()));

        validateTask(task);
        if(updatedTask.getExamId()!=null){
            Exam exam = examRepository.findById(updatedTask.getExamId()).orElseThrow(()->new ExamNotFoundException("Exam not found."));
            task.setExam(exam);
        }else{
            task.setExam(null);
        }

        Task updatedEntity = taskRepository.save(task);
        return convertToDTO(updatedEntity);
    }

    // Delete Task
    public void deleteTask(int id) {
        Task task = taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        taskRepository.delete(task);
    }

    // Mark as Completed
    public TaskResponseDTO markAsCompleted(int id) {
        Task task = taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        if (!task.isCompleted()) {
            task.setCompleted(true);
            Task markedTask = taskRepository.save(task);
            return convertToDTO(markedTask);
        }
        return convertToDTO(task);
    }

    // Change Priority
    public TaskResponseDTO changePriority(int id, TaskPriority priority) {
        Task task = taskRepository.findById(id).orElseThrow(()->new TaskNotFoundException("Task with id "+id+" not found."));
        task.setPriority(priority);
        Task prioritySetTask = taskRepository.save(task);
        return convertToDTO(prioritySetTask);
    }

    // Get Overdue Tasks
    public List<TaskResponseDTO> getOverdueTasks() {
        List<Task> tasks = taskRepository.findByIsCompletedFalseAndDueDateBefore(LocalDate.now());
        return tasks.stream().map(this::convertToDTO).toList();
    }
}