package com.studentplanner.planner.controller;

import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.service.ExamService;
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
    public Exam addExam(@RequestBody Exam exam){
        return examService.addExam(exam);
    }

    //Read All Exams
    @GetMapping
    public List<Exam> readAllExams(){
        return examService.readAllExams();
    }

    //Read Exam By Id
    @GetMapping("/{id}")
    public Exam readExamById(@PathVariable int id){
        return examService.getExamById(id);
    }

    //Update Exam
    @PutMapping("/{id}")
    public Exam updateExam(@PathVariable int id, @RequestBody Exam updatedExam){
        return examService.updateExam(id, updatedExam);
    }

    //Delete Exam
    @DeleteMapping("/{id}")
    public String deleteExam(@PathVariable int id){
        return examService.deleteExam(id);
    }

}