package com.sms.model;

/**
 * Student entity — the Model layer in the MVC architecture.
 * Extends Person to demonstrate inheritance, overrides getRole()/toString()
 * to demonstrate polymorphism, and keeps its own fields encapsulated.
 */
public class Student extends Person {

    private int id;
    private String course;
    private double marks;

    public Student() {
        super();
    }

    /** Constructor used when inserting a new student (no id yet — DB auto-generates it). */
    public Student(String name, String email, int age, String course, double marks) {
        super(name, email, age);
        this.course = course;
        this.marks = marks;
    }

    /** Constructor used when reading a full row back from the database. */
    public Student(int id, String name, String email, int age, String course, double marks) {
        super(name, email, age);
        this.id = id;
        this.course = course;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    /** Polymorphism: Student defines its own role instead of the generic Person. */
    @Override
    public String getRole() {
        return "Student";
    }

    /** Polymorphism: overriding toString() for a Student-specific representation. */
    @Override
    public String toString() {
        return String.format(
                "%-4d %-18s %-25s %-4d %-15s %-6.2f",
                id, getName(), getEmail(), getAge(), course, marks);
    }
}
