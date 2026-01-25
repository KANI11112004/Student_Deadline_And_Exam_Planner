package com.studentplanner.planner.service;

import org.springframework.stereotype.Service;

import com.studentplanner.planner.model.Exam;
import com.studentplanner.planner.model.Task;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

@Service
public class PlannerService {
    //Collections and Id
    private List<Task> tasks;
    private List<Exam> exams;
    private int nextTaskId;
    private int nextExamId;


    //Default Constructor
    public PlannerService(){
        tasks = new ArrayList<>();
        exams = new ArrayList<>();
        this.nextTaskId=1;
        this.nextExamId=1;

    }

    //Helper Method
    private boolean isValidDate(LocalDate dueDate){
        if(dueDate.isBefore(LocalDate.now())){
            return false;
        }
        return true;
    }
    //Add Tasks
    public Task addTask(Task task){
        Task taskWithId = new Task(nextTaskId,task.getTaskName(), task.getSubject(), task.getDueDate());
        nextTaskId++;
        tasks.add(taskWithId);
        return taskWithId;
    }
    //Read All Tasks
    public List<Task> getAllTasks(){
        return tasks;
    }
    //Read Task By Id
    public Task getTastById(int id){
        for(Task task: tasks){
            if(task.getId()==id){
                return task;
            }
        }
        return null;
    }
    //Update Task
    public boolean updateTask(int id, String newTaskName, String newSubject, LocalDate newDueDate){
        Task task = getTastById(id);
        if(!isValidDate(newDueDate)){
            return false;
        }
        if(task==null){
            return false;
        }

        task.setTaskName(newTaskName);
        task.setSubject(newSubject);
        task.setDate(newDueDate);
        return true;
    }
    //Mark as Completed
    public boolean markAsCompleted(int id){
        Task task = getTastById(id);
        if(task==null){
            return false;
        }
        task.setCompleted(true);
        return true;
    }
    //Delete Task
    public boolean deleteTask(int id){
        Task task = getTastById(id);
        if(task==null){
            return false;
        }
        tasks.remove(task);
        return true;
    }

    //Add Exam
    public Exam addExam(Exam exam){
        exams.add(exam);
        return exam;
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
    public boolean updateExam(int id, String newExamSubject, String newExamType, LocalDate newExamDate){
        if(!isValidDate(newExamDate)){
            return false;
        }
        Exam exam = getExamById(id);
        if(exam==null){
            return false;
        }

        exam.setExamSubject(newExamSubject);
        exam.setExamType(newExamType);
        exam.setExamDate(newExamDate);
        return true;
    }
    //Delete Exam
    public boolean deleteExam(int id){
        Exam exam = getExamById(id);
        if(exam==null){
            return false;
        }
        exams.remove(exam);
        return true;
    }
}