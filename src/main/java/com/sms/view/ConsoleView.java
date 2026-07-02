package com.sms.view;

import com.sms.controller.StudentController;
import com.sms.exception.StudentNotFoundException;
import com.sms.model.Student;
import com.sms.util.ValidationUtil;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based View layer. Responsible only for displaying menus,
 * collecting/validating raw user input, and delegating every piece of
 * business logic to the Controller — no SQL or business rules live here.
 */
public class ConsoleView {

    private final Scanner scanner = new Scanner(System.in);
    private final StudentController controller = new StudentController();

    public void start() {
        System.out.println("=========================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM (Core Java)  ");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleAddStudent();
                case "2" -> handleViewAllStudents();
                case "3" -> handleSearchById();
                case "4" -> handleSearchByCourse();
                case "5" -> handleUpdateStudent();
                case "6" -> handleDeleteStudent();
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n----------------- MENU -----------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Search Students by Course");
        System.out.println("5. Update Student");
        System.out.println("6. Delete Student");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private void handleAddStudent() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            System.out.print("Age: ");
            int age = ValidationUtil.parseIntSafe(scanner.nextLine());

            System.out.print("Course: ");
            String course = scanner.nextLine();

            System.out.print("Marks (0-100): ");
            double marks = ValidationUtil.parseDoubleSafe(scanner.nextLine());

            Student saved = controller.addStudent(name, email, age, course, marks);
            System.out.println("Student added successfully with ID: " + saved.getId());

        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Failed to add student: " + e.getMessage());
        }
    }

    private void handleViewAllStudents() {
        try {
            List<Student> students = controller.getAllStudents();
            if (students.isEmpty()) {
                System.out.println("No student records found.");
                return;
            }
            printTableHeader();
            students.forEach(System.out::println);
        } catch (RuntimeException e) {
            System.out.println("Failed to fetch students: " + e.getMessage());
        }
    }

    private void handleSearchById() {
        try {
            System.out.print("Enter Student ID: ");
            int id = ValidationUtil.parseIntSafe(scanner.nextLine());
            Student student = controller.getStudent(id);
            printTableHeader();
            System.out.println(student);
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Failed to fetch student: " + e.getMessage());
        }
    }

    private void handleSearchByCourse() {
        try {
            System.out.print("Enter Course name: ");
            String course = scanner.nextLine();
            List<Student> students = controller.getStudentsByCourse(course);
            if (students.isEmpty()) {
                System.out.println("No students found for course: " + course);
                return;
            }
            printTableHeader();
            students.forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Failed to search students: " + e.getMessage());
        }
    }

    private void handleUpdateStudent() {
        try {
            System.out.print("Enter Student ID to update: ");
            int id = ValidationUtil.parseIntSafe(scanner.nextLine());

            // Show existing record first so the user knows what they're editing.
            Student existing = controller.getStudent(id);
            printTableHeader();
            System.out.println(existing);

            System.out.print("New Name [" + existing.getName() + "]: ");
            String name = orDefault(scanner.nextLine(), existing.getName());

            System.out.print("New Email [" + existing.getEmail() + "]: ");
            String email = orDefault(scanner.nextLine(), existing.getEmail());

            System.out.print("New Age [" + existing.getAge() + "]: ");
            String ageInput = scanner.nextLine();
            int age = ageInput.isBlank() ? existing.getAge() : ValidationUtil.parseIntSafe(ageInput);

            System.out.print("New Course [" + existing.getCourse() + "]: ");
            String course = orDefault(scanner.nextLine(), existing.getCourse());

            System.out.print("New Marks [" + existing.getMarks() + "]: ");
            String marksInput = scanner.nextLine();
            double marks = marksInput.isBlank() ? existing.getMarks() : ValidationUtil.parseDoubleSafe(marksInput);

            controller.updateStudent(id, name, email, age, course, marks);
            System.out.println("Student updated successfully.");

        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Failed to update student: " + e.getMessage());
        }
    }

    private void handleDeleteStudent() {
        try {
            System.out.print("Enter Student ID to delete: ");
            int id = ValidationUtil.parseIntSafe(scanner.nextLine());

            System.out.print("Are you sure you want to delete student " + id + "? (y/n): ");
            String confirm = scanner.nextLine().trim();
            if (!confirm.equalsIgnoreCase("y")) {
                System.out.println("Delete cancelled.");
                return;
            }

            controller.deleteStudent(id);
            System.out.println("Student deleted successfully.");

        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Failed to delete student: " + e.getMessage());
        }
    }

    private void printTableHeader() {
        System.out.printf("%-4s %-18s %-25s %-4s %-15s %-6s%n",
                "ID", "Name", "Email", "Age", "Course", "Marks");
        System.out.println("---------------------------------------------------------------------");
    }

    private String orDefault(String input, String fallback) {
        return input.isBlank() ? fallback : input;
    }
}
