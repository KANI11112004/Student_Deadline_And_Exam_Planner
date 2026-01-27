package com.studentplanner.planner.controller;

import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.service.PlannerService;
import java.util.List;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/exams")
public class ExamController {

    private final PlannerService plannerService;

    public ExamController(PlannerService plannerService){
        this.plannerService=plannerService;
    }
    //AddExam
    @PostMapping("/exams")
    public Exam addExam(@RequestBody Exam exam){
        return plannerService.addExam(exam);
    }

    //Read All Exams
    @GetMapping("/exams")
    public List<Exam> readAllExams(){
        return plannerService.readAllExams();
    }

    //Read Exam By Id
    @GetMapping("/exams/{id}")
    public Exam readExamById(@PathVariable int id){
        return plannerService.getExamById(id);
    }

    //Update Exam
    @PutMapping("/exams/{id}")
    public Exam updateExam(@PathVariable int id, @RequestBody Exam updatedExam){
        return plannerService.updateExam(id, updatedExam);
    }

    //Delete Exam
    @DeleteMapping("/exams/{id}")
    public String deleteExam(@PathVariable int id){
        return plannerService.deleteExam(id);
    }

}