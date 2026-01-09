import service.PlannerService;
import model.Task;
import model.Exam;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PlannerService plannerService = new PlannerService();

        int choice;

        do {
            System.out.println("\n--- Student Planner ---");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Mark Task Completed");
            System.out.println("5. Delete Task");
            System.out.println("6. Add Exam");
            System.out.println("7. View all Exams"); 
            System.out.println("8. Update Exam");
            System.out.println("9. Delete Exam");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    // Add Task
                    System.out.print("Task name: ");
                    String name = sc.nextLine();

                    System.out.print("Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Due date (yyyy-mm-dd): ");
                    LocalDate dueDate = LocalDate.parse(sc.nextLine());

                    boolean added = plannerService.addTask(name, subject, dueDate);

                    if (added) {
                        System.out.println("Task added successfully.");
                    } else {
                        System.out.println("Task not added.");
                    }

                    break;

                case 2:
                    // View All tasks
                    if (plannerService.getAllTasks().isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        for (Task task : plannerService.getAllTasks()) {
                            System.out.println(task);
                        }
                    }
                    break;

                case 3:
                    // Update task
                    System.out.print("Enter task ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New task name: ");
                    String newName = sc.nextLine();

                    System.out.print("New subject: ");
                    String newSubject = sc.nextLine();

                    System.out.print("New due date (yyyy-mm-dd): ");
                    LocalDate newDueDate = LocalDate.parse(sc.nextLine());

                    boolean updated = plannerService.updateTask(
                            updateId, newName, newSubject, newDueDate);

                    if (updated) {
                        System.out.println("Task updated successfully.");
                    } else {
                        System.out.println("Task could not be updated.");
                    }
                    break;

                case 4:
                    // Mark completed
                    System.out.print("Enter task ID to mark completed: ");
                    int completeId = sc.nextInt();
                    sc.nextLine();

                    boolean completed = plannerService.markAsCompleted(completeId);

                    if (completed) {
                        System.out.println("Task marked as completed.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 5:
                    // Delete Task
                    System.out.print("Enter task ID to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    boolean deleted = plannerService.deleteTask(deleteId);

                    if (deleted) {
                        System.out.println("Task deleted successfully.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 6:
                    //Add Exam
                    System.out.print("Subject: ");
                    String examSubject = sc.nextLine();

                    System.out.print("Exam type (Midsem/Endsem/etc): ");
                    String examType = sc.nextLine();

                    System.out.print("Exam date (yyyy-mm-dd): ");
                    LocalDate examDate = LocalDate.parse(sc.nextLine());

                    boolean addedExam = plannerService.addExam(examSubject, examType, examDate);

                    if (addedExam) {
                        System.out.println("Exam added successfully.");
                    } else {
                        System.out.println("Exam cannot be added.");
                    }

                    break;

                case 7:
                    //View All Exams
                    if (plannerService.getAllEXams().isEmpty()) {
                        System.out.println("No exams scheduled.");
                    } else {
                        for (Exam exam : plannerService.getAllEXams()) {
                            System.out.println(exam);
                        }
                    }
                    break;

                case 8:
                    //Update Exam
                    System.out.print("Enter exam ID to update: ");
                    int examUpdateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New subject: ");
                    String newExamSubject = sc.nextLine();

                    System.out.print("New exam type: ");
                    String newExamType = sc.nextLine();

                    System.out.print("New exam date (yyyy-mm-dd): ");
                    LocalDate newExamDate = LocalDate.parse(sc.nextLine());

                    boolean examUpdated = plannerService.updateExam(
                            examUpdateId, newExamSubject, newExamType, newExamDate);

                    if (examUpdated) {
                        System.out.println("Exam updated successfully.");
                    } else {
                        System.out.println("Updation failed!");
                    }
                    break;

                case 9:
                    //Delete Exam
                    System.out.print("Enter exam ID to delete: ");
                    int examDeleteId = sc.nextInt();
                    sc.nextLine();

                    boolean examDeleted = plannerService.deleteExam(examDeleteId);

                    if (examDeleted) {
                        System.out.println("Exam deleted successfully.");
                    } else {
                        System.out.println("Exam not found.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
}
