package com.studentplanner.planner.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentplanner.planner.dto.ExamRequestDTO;
import com.studentplanner.planner.dto.ExamResponseDTO;
import com.studentplanner.planner.exception.ExamNotFoundException;
import com.studentplanner.planner.exception.InvalidExamException;
import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.repository.ExamRepository;

import java.util.List;
import java.time.LocalDate;

@Service
public class ExamService {
    @Autowired
    private ExamRepository examRepository;

    //Default Constructor
    public ExamService(){
    }

    //Exam entity to ExamResponseDTO Conversion
    private ExamResponseDTO convertToExamResponseDTO(Exam exam){
        return new ExamResponseDTO(
            exam.getId(),
            exam.getExamSubject(),
            exam.getExamType(),
            exam.getDueExamDate()
        );
    }

    //ExamRequestDTO to entity conversion
    private Exam convertToExamEntity(ExamRequestDTO request){
        return new Exam(
            request.getId(),
            request.getExamSubject(),
            request.getExamType(),
            request.getDueExamDate()
        );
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
    public ExamResponseDTO addExam(ExamRequestDTO exam){
        Exam examEntity = convertToExamEntity(exam);
        validateExam(examEntity);
        Exam savedExam = examRepository.save(examEntity);
        return convertToExamResponseDTO(savedExam);
    }
    //Read all exams
    public List<ExamResponseDTO> readAllExams(){
        List<Exam> exams = examRepository.findAll();
        return exams.stream().map(this::convertToExamResponseDTO).toList();
    }
    //Read exam by id
    public ExamResponseDTO getExamById(int id){
        Exam exam = examRepository.findById(id).orElseThrow(()-> new ExamNotFoundException("Exam with id "+id+" not found."));
        return convertToExamResponseDTO(exam);
    }
    //Update Exam
    public ExamResponseDTO updateExam(int id, ExamRequestDTO request){
        Exam exam = examRepository.findById(id).orElseThrow(()-> new ExamNotFoundException("Exam with id "+id+ "not found."));
        
        exam.setExamSubject(request.getExamSubject());
        exam.setExamType(request.getExamType());
        exam.setDueExamDate(request.getDueExamDate());
        validateExam(exam);
        Exam updatedExam = examRepository.save(exam);
        return convertToExamResponseDTO(updatedExam);
    }
    //Delete Exam
    public void deleteExam(int id){
        Exam exam = examRepository.findById(id).orElseThrow(()-> new ExamNotFoundException("Exam with id "+id+ "not found."));
        examRepository.delete(exam);
    }
}