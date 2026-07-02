package com.sms.exception;

/**
 * Custom checked exception thrown when a requested student record
 * does not exist in the database. Keeping this as a dedicated exception
 * (rather than reusing generic exceptions) makes error handling in the
 * Controller/View layers explicit and production-quality.
 */
public class StudentNotFoundException extends Exception {

    public StudentNotFoundException(String message) {
        super(message);
    }

    public StudentNotFoundException(int studentId) {
        super("No student found with ID: " + studentId);
    }
}
