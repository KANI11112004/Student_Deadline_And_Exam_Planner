package com.studentplanner.planner.controller;

import com.studentplanner.planner.dto.ExamRequestDTO;
import com.studentplanner.planner.dto.ExamResponseDTO;
import com.studentplanner.planner.service.ExamService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.web.bind.annotation.*;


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
    public List<ExamResponseDTO> readAllExams(){
        return examService.readAllExams();
    }

    //Read Exam By Id
    @GetMapping("/{id}")
    public ExamResponseDTO readExamById(@PathVariable int id){
        return examService.getExamById(id);
    }

    //Update Exam
    @PutMapping("/{id}")
    public ExamResponseDTO updateExam(@PathVariable int id, @RequestBody @Valid ExamRequestDTO request){
        return examService.updateExam(id, request);
    }

    //Delete Exam
    @DeleteMapping("/{id}")
    public void deleteExam(@PathVariable int id){
        examService.deleteExam(id);
    }

}