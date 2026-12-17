package com.studentplanner.planner.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TaskResponseDTO {
    //Fields
    private Long id;
    private String taskName;
    private String subject;
    private LocalDate dueDate;
    private boolean completed;
    private String priority;
    private Long examId;

}
