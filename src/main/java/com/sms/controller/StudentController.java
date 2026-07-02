package com.sms.controller;

import com.sms.dao.StudentDAO;
import com.sms.dao.StudentDAOImpl;
import com.sms.exception.StudentNotFoundException;
import com.sms.model.Student;
import com.sms.util.ValidationUtil;

import java.sql.SQLException;
import java.util.List;

/**
 * Controller layer — sits between the View (console) and the DAO
 * (database), owns all business/validation logic, and translates
 * low-level SQLExceptions into friendly messages for the View.
 * This is the "C" in MVC: the View never talks to the DAO directly.
 */
public class StudentController {

    private final StudentDAO studentDAO;

    public StudentController() {
        this.studentDAO = new StudentDAOImpl();
    }

    /** Allows a different DAO implementation to be injected (e.g. for unit tests). */
    public StudentController(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public Student addStudent(String name, String email, int age, String course, double marks) {
        validateStudentInput(name, email, age, course, marks);
        Student student = new Student(name.trim(), email.trim(), age, course.trim(), marks);
        try {
            return studentDAO.create(student);
        } catch (SQLException e) {
            throw new RuntimeException("Database error while adding student: " + e.getMessage(), e);
        }
    }

    public Student getStudent(int id) throws StudentNotFoundException {
        if (!ValidationUtil.isPositiveId(id)) {
            throw new IllegalArgumentException("Student ID must be a positive number.");
        }
        try {
            return studentDAO.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Database error while fetching student: " + e.getMessage(), e);
        }
    }

    public List<Student> getAllStudents() {
        try {
            return studentDAO.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("Database error while fetching students: " + e.getMessage(), e);
        }
    }

    public List<Student> getStudentsByCourse(String course) {
        if (ValidationUtil.isNullOrBlank(course)) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        try {
            return studentDAO.findByCourse(course.trim());
        } catch (SQLException e) {
            throw new RuntimeException("Database error while searching students: " + e.getMessage(), e);
        }
    }

    public boolean updateStudent(int id, String name, String email, int age, String course, double marks)
            throws StudentNotFoundException {
        if (!ValidationUtil.isPositiveId(id)) {
            throw new IllegalArgumentException("Student ID must be a positive number.");
        }
        validateStudentInput(name, email, age, course, marks);
        Student student = new Student(id, name.trim(), email.trim(), age, course.trim(), marks);
        try {
            return studentDAO.update(student);
        } catch (SQLException e) {
            throw new RuntimeException("Database error while updating student: " + e.getMessage(), e);
        }
    }

    public boolean deleteStudent(int id) throws StudentNotFoundException {
        if (!ValidationUtil.isPositiveId(id)) {
            throw new IllegalArgumentException("Student ID must be a positive number.");
        }
        try {
            return studentDAO.delete(id);
        } catch (SQLException e) {
            throw new RuntimeException("Database error while deleting student: " + e.getMessage(), e);
        }
    }

    /** Central validation used by both add and update flows. */
    private void validateStudentInput(String name, String email, int age, String course, double marks) {
        if (ValidationUtil.isNullOrBlank(name)) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (!ValidationUtil.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
        if (!ValidationUtil.isValidAge(age)) {
            throw new IllegalArgumentException("Age must be between 1 and 119.");
        }
        if (ValidationUtil.isNullOrBlank(course)) {
            throw new IllegalArgumentException("Course cannot be empty.");
        }
        if (!ValidationUtil.isValidMarks(marks)) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
    }
}
