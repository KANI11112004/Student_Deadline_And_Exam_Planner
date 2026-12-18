package com.studentplanner.planner.model;
import jakarta.persistence.*;


import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Setter;
import lombok.Getter;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    private String examSubject;
    private String examType;
    private LocalDate dueExamDate;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "exam", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Task> tasks = new ArrayList<>();

    @Override
    public String toString(){
        return "Id: "+id+
               ", Exam Subject: "+examSubject+
               ", Exam Type: "+examType+
               ", Exam Date: "+dueExamDate;
    }


}
