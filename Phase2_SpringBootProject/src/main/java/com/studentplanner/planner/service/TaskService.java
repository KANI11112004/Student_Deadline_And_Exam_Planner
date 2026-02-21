package com.studentplanner.planner.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentplanner.planner.dto.TaskRequestDTO;
import com.studentplanner.planner.dto.TaskResponseDTO;
import com.studentplanner.planner.exception.InvalidTaskException;
import com.studentplanner.planner.exception.TaskNotFoundException;
import com.studentplanner.planner.model.Task;
import com.studentplanner.planner.model.TaskPriority;
import com.studentplanner.planner.repository.TaskRepository;

import java.util.List;
import java.time.LocalDate;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    // Default Constructor
    public TaskService() {}

    private TaskResponseDTO convertToDTO(Task task){
        return new TaskResponseDTO(
            task.getId(),
            task.getTaskName(),
            task.getSubject(),
            task.isCompleted(),
            task.getDueDate(),task.getPriority().name()
        );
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

    // Helper Method
    private void validateTask(Task task) {
        if (task == null) {
            throw new InvalidTaskException("Task cannot be null.");
        }

        if (task.getTaskName() == null || task.getTaskName().trim().isEmpty()) {
            throw new InvalidTaskException("Task name is required.");
        }

        if (task.getSubject() == null || task.getSubject().trim().isEmpty()) {
            throw new InvalidTaskException("Subject is required.");
        }

        if (task.getDueDate() == null) {
            throw new InvalidTaskException("Due date is required.");
        }

        if (task.getDueDate().isBefore(LocalDate.now())) {
            throw new InvalidTaskException("Due date cannot be in the past.");
        }

        if (task.getPriority() == null) {
            task.setPriority(TaskPriority.MEDIUM);
        }
    }

    // Add Tasks
    public Task addTask(Task task) {
        validateTask(task);
        return taskRepository.save(task);
    }

    // Read All Tasks
    public List<Task> getTasks(Boolean complete, TaskPriority priority) {
        if (complete != null && priority != null) {
            return taskRepository.findByIsCompletedAndPriority(complete, priority);
        }
        if (complete != null) {
            return taskRepository.findByIsCompleted(complete);
        }
        if (priority != null) {
            return taskRepository.findByPriority(priority);
        }

        return taskRepository.findAll();
    }

    // Read Task By Id
    public Task getTaskById(Integer id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " not found."));
    }

    // Update Task
    public Task updateTask(int id, Task updatedTask) {
        Task task = getTaskById(id);
        validateTask(updatedTask);

        task.setTaskName(updatedTask.getTaskName());
        task.setSubject(updatedTask.getSubject());
        task.setDate(updatedTask.getDueDate());
        task.setPriority(updatedTask.getPriority());
        return taskRepository.save(task);
    }

    // Delete Task
    public void deleteTask(int id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    // Mark as Completed
    public Task markAsCompleted(int id) {
        Task task = getTaskById(id);
        if (!task.isCompleted()) {
            task.setCompleted(true);
            return taskRepository.save(task);
        }
        return task;
    }

    // Change Priority
    public Task changePriority(int id, TaskPriority priority) {
        Task task = getTaskById(id);
        task.setPriority(priority);
        return taskRepository.save(task);
    }

    // Get Overdue Tasks
    public List<Task> getOverdueTasks() {
        return taskRepository.findByIsCompletedFalseAndDueDateBefore(LocalDate.now());
    }
}