package com.studentplanner.planner.dto;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class TaskRequestDTO {

    //Fields
    @NotBlank(message = "Task name cannot be empty.")
    private String taskName;

    @NotBlank(message = "Subject cannot be empty.")
    private String subject;

    @NotNull(message = "Due date is required.")
    private LocalDate dueDate;

    @NotBlank(message = "Priority cannot be empty.")
    private String priority;
    
    private Long examId;
}
