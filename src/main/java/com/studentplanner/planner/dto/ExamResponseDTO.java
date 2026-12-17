package com.studentplanner.planner.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ExamResponseDTO {
    //Fields
    private Long id;
    private String examSubject;
    private String examType;
    private LocalDate dueExamDate;

}