package com.sms.dao;

import com.sms.exception.StudentNotFoundException;
import com.sms.model.Student;
import com.sms.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC implementation of StudentDAO.
 * Every query uses a PreparedStatement (parameterised — never string
 * concatenation) to prevent SQL injection, and every resource is opened
 * with try-with-resources so connections/statements/result sets are always
 * closed, even on exceptions.
 */
public class StudentDAOImpl implements StudentDAO {

    private static final String INSERT_SQL =
            "INSERT INTO students (name, email, age, course, marks) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM students WHERE id = ?";
    private static final String SELECT_ALL_SQL =
            "SELECT * FROM students ORDER BY id";
    private static final String SELECT_BY_COURSE_SQL =
            "SELECT * FROM students WHERE course = ? ORDER BY id";
    private static final String UPDATE_SQL =
            "UPDATE students SET name = ?, email = ?, age = ?, course = ?, marks = ? WHERE id = ?";
    private static final String DELETE_SQL =
            "DELETE FROM students WHERE id = ?";

    @Override
    public Student create(Student student) throws SQLException {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());
            ps.setDouble(5, student.getMarks());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating student failed, no rows affected.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    student.setId(generatedKeys.getInt(1));
                }
            }
            return student;
        }
    }

    @Override
    public Student findById(int id) throws SQLException, StudentNotFoundException {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        throw new StudentNotFoundException(id);
    }

    @Override
    public List<Student> findAll() throws SQLException {
        List<Student> students = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(mapRow(rs));
            }
        }
        return students;
    }

    @Override
    public List<Student> findByCourse(String course) throws SQLException {
        List<Student> students = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_COURSE_SQL)) {

            ps.setString(1, course);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    students.add(mapRow(rs));
                }
            }
        }
        return students;
    }

    @Override
    public boolean update(Student student) throws SQLException, StudentNotFoundException {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());
            ps.setDouble(5, student.getMarks());
            ps.setInt(6, student.getId());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new StudentNotFoundException(student.getId());
            }
            return true;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException, StudentNotFoundException {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new StudentNotFoundException(id);
            }
            return true;
        }
    }

    /** Maps a single ResultSet row to a Student object. */
    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getInt("age"),
                rs.getString("course"),
                rs.getDouble("marks")
        );
    }
}
