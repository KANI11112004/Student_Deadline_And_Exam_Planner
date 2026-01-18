package service;

import model.Task;
import model.Exam;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class PlannerService {

    // Collections to store tasks and exams
    private List<Task> tasks;
    private List<Exam> exams;

    // Auto-increment IDs
    private int nextTaskId;
    private int nextExamId;

    // Constructor
    public PlannerService() {
        tasks = new ArrayList<>();
        exams = new ArrayList<>();
        nextTaskId = 1;
        nextExamId = 1;
    }

    //Helper Method
    private boolean isValidDate(LocalDate date){
        return !date.isBefore(LocalDate.now());
    }

    // Add Tasks
    public boolean addTask(String taskName, String subject, LocalDate dueDate) {
        if(!isValidDate(dueDate)){
            System.out.println("Invalid due date...cannot be in the past.");
            return false;
        }

        Task newTask = new Task(nextTaskId, taskName, subject, dueDate);
        tasks.add(newTask);
        nextTaskId++;
        return true;
    }

    // Read All Tasks
    public List<Task> getAllTasks() {
        return tasks;
    }

    // Read task by ID
    public Task getTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    // Update Allowed Fields
    public boolean updateTask(int id, String newName, String newSubject, LocalDate newDueDate) {
        Task task = getTaskById(id);
        if (task == null) {
            return false;
        }

        if(!isValidDate(newDueDate)){
            System.out.println("Invalid due date...cannot be in the past.");
            return false;
        }

        task.setTaskName(newName);
        task.setSubject(newSubject);
        task.setDueDate(newDueDate);
        return true;
    }

    // Mark As Completed
    public boolean markAsCompleted(int id) {
        Task task = getTaskById(id);
        if (task == null) {
            return false;
        }

        task.setCompleted(true);
        return true;
    }

    // Delete Task
    public boolean deleteTask(int id) {
        Task task = getTaskById(id);
        if (task == null)
            return false;

        tasks.remove(task);
        return true;
    }

    // Add Exam
    public boolean addExam(String subject, String examType, LocalDate dueExamDate) {
        if(!isValidDate(dueExamDate)){
            System.out.println("Invalid due date...cannot be in the past.");
            return false;
        }
        Exam exam = new Exam(nextExamId, subject, examType, dueExamDate);
        exams.add(exam);
        nextExamId++;
        return true;
    }

    // Read All Exams
    public List<Exam> getAllEXams() {
        return exams;
    }

    // Read Exam by Id
    public Exam getExamById(int id) {
        for (Exam exam : exams) {
            if (exam.getId() == id) {
                return exam;
            }
        }
        return null;
    }

    // Update Exam
    public boolean updateExam(int id, String newSub, String newType, LocalDate newExamDate) {
        Exam exam = getExamById(id);
        if (exam == null)
            return false;

        if(!isValidDate(newExamDate)){
            System.out.println("Invalid due date...cannot be in the past.");
            return false;
        }

        exam.setSubject(newSub);
        exam.setExamType(newType);
        exam.setExamDate(newExamDate);
        return true;
    }

    // Delete Exam
    public boolean deleteExam(int id) {
        Exam exam = getExamById(id);
        if (exam == null)
            return false;

        exams.remove(exam);
        return true;
    }

}
