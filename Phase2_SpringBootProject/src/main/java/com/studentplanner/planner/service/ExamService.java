package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.studentplanner.planner.dto.ExamRequestDTO;
import com.studentplanner.planner.dto.ExamResponseDTO;

import com.studentplanner.planner.exception.ExamNotFoundException;
import com.studentplanner.planner.exception.InvalidExamException;

import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.model.User;

import com.studentplanner.planner.repository.ExamRepository;
import com.studentplanner.planner.repository.UserRepository;

import java.time.LocalDate;

@Service
public class ExamService {

    private ExamRepository examRepository;
    private UserRepository userRepository;

    //Constructor Injection
    public ExamService(ExamRepository examRepository, UserRepository userRepository){
        this.examRepository = examRepository;
        this.userRepository = userRepository;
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
        if(exam.getDueExamDate().isBefore(LocalDate.now())){
            throw new InvalidExamException("Exam Date cannot be in the past.");
        }
    }

    private User getUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (User)authentication.getPrincipal();
    }

    //Add Exam
    public ExamResponseDTO addExam(ExamRequestDTO exam){
        Exam examEntity = convertToExamEntity(exam);
        validateExam(examEntity);

        User user = getUser();
        examEntity.setUser(user);

        Exam savedExam = examRepository.save(examEntity);
        return convertToExamResponseDTO(savedExam);
    }
    //Read all exams
    public Page<ExamResponseDTO> readAllExams(Pageable pageable){
        User user = getUser();
        Page<Exam> examPage = examRepository.findByUser(user,pageable);

        return examPage.map(this::convertToExamResponseDTO);
    }
    //Read exam by id
    public ExamResponseDTO getExamById(int id){
        User user = getUser();
        Exam exam = examRepository.findByUserAndId(user,id).orElseThrow(()-> new ExamNotFoundException("Exam with id "+id+" not found."));
        return convertToExamResponseDTO(exam);
    }
    //Update Exam
    public ExamResponseDTO updateExam(int id, ExamRequestDTO request){
        User user = getUser();
        Exam exam = examRepository.findByUserAndId(user,id).orElseThrow(()-> new ExamNotFoundException("Exam with id "+id+ "not found."));
        
        exam.setExamSubject(request.getExamSubject());
        exam.setExamType(request.getExamType());
        exam.setDueExamDate(request.getDueExamDate());
        validateExam(exam);
        Exam updatedExam = examRepository.save(exam);
        return convertToExamResponseDTO(updatedExam);
    }
    //Delete Exam
    public void deleteExam(int id){
        User user = getUser();
        Exam exam = examRepository.findByUserAndId(user,id).orElseThrow(()-> new ExamNotFoundException("Exam with id "+id+ "not found."));
        examRepository.delete(exam);
    }
}