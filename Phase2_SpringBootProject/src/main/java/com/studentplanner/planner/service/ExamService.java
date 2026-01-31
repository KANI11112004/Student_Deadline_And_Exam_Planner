package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;

import com.studentplanner.planner.exception.ExamNotFoundException;
import com.studentplanner.planner.exception.InvalidExamException;
import com.studentplanner.planner.model.Exam;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

@Service
public class ExamService {
    private List<Exam> exams;
    private int nextExamId;

    //Default Constructor
    public ExamService(){
        exams = new ArrayList<>();
        this.nextExamId=1;
    }

    //Helper Method
    private void validateExam(Exam exam){
        if(exam==null){
            throw new InvalidExamException("Exam cannot be null.");
        }
        if(exam.getExamSubject()==null || exam.getExamSubject().trim().isEmpty()){
            throw new InvalidExamException("Exam suject is required.");
        }
        if(exam.getExamType()==null || exam.getExamType().trim().isEmpty()){
            throw new InvalidExamException("Exam type is required.");
        }
        if(exam.getDueExamDate()==null){
            throw new InvalidExamException("Exam Date is required.");
        }
        if(exam.getDueExamDate().isBefore(LocalDate.now())){
            throw new InvalidExamException("Exam Date cannot be in the past.");
        }
    }

    //Add Exam
    public Exam addExam(Exam exam){
        validateExam(exam);
        Exam examWithId = new Exam(nextExamId,exam.getExamSubject(),exam.getExamType(),exam.getDueExamDate());
        nextExamId++;
        exams.add(examWithId);
        return examWithId;
    }
    //Read all exams
    public List<Exam> readAllExams(){
        return exams;
    }
    //Read exam by id
    public Exam getExamById(int id){
        for(Exam exam: exams){
            if(exam.getId()==id){
                return exam;
            }
        }
        throw new ExamNotFoundException("Exam with id "+id+" not found.");
    }
    //Update Exam
    public Exam updateExam(int id, Exam updatedExam){
        Exam exam = getExamById(id);
        validateExam(updatedExam);

        exam.setExamSubject(updatedExam.getExamSubject());
        exam.setExamType(updatedExam.getExamType());
        exam.setDueExamDate(updatedExam.getDueExamDate());
        return exam;
    }
    //Delete Exam
    public void deleteExam(int id){
        Exam exam = getExamById(id);
        exams.remove(exam);
    }
}