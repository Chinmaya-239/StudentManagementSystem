package com.sms.dao;

import com.sms.exception.StudentNotFoundException;
import com.sms.model.Student;

import java.sql.SQLException;
import java.util.List;

/**
 * Data Access Object contract for Student persistence.
 * Coding to an interface (abstraction) means the Controller never depends
 * on the concrete JDBC implementation — a different implementation
 * (e.g. a different DB, or an in-memory fake for testing) could be swapped
 * in without touching Controller or View code.
 */
public interface StudentDAO {

    Student create(Student student) throws SQLException;

    Student findById(int id) throws SQLException, StudentNotFoundException;

    List<Student> findAll() throws SQLException;

    List<Student> findByCourse(String course) throws SQLException;

    boolean update(Student student) throws SQLException, StudentNotFoundException;

    boolean delete(int id) throws SQLException, StudentNotFoundException;
}
