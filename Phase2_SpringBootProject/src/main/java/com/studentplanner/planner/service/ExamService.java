package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;

import com.studentplanner.planner.model.Exam;
import java.util.List;
import java.util.ArrayList;

@Service
public class ExamService {
    private List<Exam> exams;
    private int nextExamId;

    //Default Constructor
    public ExamService(){
        exams = new ArrayList<>();
        this.nextExamId=1;
    }

    //Add Exam
    public Exam addExam(Exam exam){
        Exam examWithId = new Exam(nextExamId,exam.getExamSubject(),exam.getExamType(),exam.getExamDate());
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
        return null;
    }
    //Update Exam
    public Exam updateExam(int id, Exam updatedExam){
        Exam exam = getExamById(id);

        exam.setExamSubject(updatedExam.getExamSubject());
        exam.setExamType(updatedExam.getExamType());
        exam.setExamDate(updatedExam.getExamDate());
        return exam;
    }
    //Delete Exam
    public String deleteExam(int id){
        Exam exam = getExamById(id);
        if(exam==null){
            return "Exam not listed";
        }
        exams.remove(exam);
        return "Exam removed from the list.";
    }
}