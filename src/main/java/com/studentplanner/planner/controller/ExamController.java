package com.studentplanner.planner.controller;

import com.studentplanner.planner.dto.ExamRequestDTO;
import com.studentplanner.planner.dto.ExamResponseDTO;
import com.studentplanner.planner.service.ExamService;

import jakarta.validation.Valid;


import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;


@RestController
@RequestMapping("/exams")
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService){
        this.examService=examService;
    }
    //AddExam
    @PostMapping
    public ExamResponseDTO addExam(@RequestBody @Valid ExamRequestDTO exam){
        return examService.addExam(exam);
    }

    //Read All Exams
    @GetMapping
    public Page<ExamResponseDTO> readAllExams(@ParameterObject @PageableDefault(size = 5) Pageable pageable){
        return examService.readAllExams(pageable);
    }

    //Read Exam By Id
    @GetMapping("/{id}")
    public ExamResponseDTO readExamById(@PathVariable Long id){
        return examService.getExamById(id);
    }

    //Update Exam
    @PutMapping("/{id}")
    public ExamResponseDTO updateExam(@PathVariable Long id, @RequestBody @Valid ExamRequestDTO request){
        return examService.updateExam(id, request);
    }

    //Delete Exam
    @DeleteMapping("/{id}")
    public void deleteExam(@PathVariable Long id){
        examService.deleteExam(id);
    }

}