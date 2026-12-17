package com.studentplanner.planner.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ExamRequestDTO {
    //Fields
    private Long id;
    @NotBlank(message = "Exam subject cannot be blank.")
    private String examSubject;
    @NotBlank(message = "Exam type cannot be blank.")
    private String examType;
    @NotNull(message = "Due exam date is required.")
    private LocalDate dueExamDate;

}