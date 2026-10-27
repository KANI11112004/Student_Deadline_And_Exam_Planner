package com.studentplanner.planner.model;

import jakarta.persistence.*;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Table(name="tasks")
@NoArgsConstructor 
@AllArgsConstructor 
@Getter 
@Setter 
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private String taskName;
    private String subject;
    private LocalDate dueDate;
    private boolean isCompleted=false;

    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "exam_id", nullable = true)
    private Exam exam;

    @Override
    public String toString() {
        return "Id: " + id +
                ", TaskName: " + taskName +
                ", Subject: " + subject +
                ", DueDate: " + dueDate +
                ", Status: " + (isCompleted ? "Completed" : "Pending")+
                ", Priority: " + priority;
    }

}