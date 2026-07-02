package com.sms.model;

/**
 * Abstract base class demonstrating OOP concepts: encapsulation & abstraction.
 * Person is deliberately kept generic so it can be extended by any
 * "person-like" entity in the system (Student, Faculty, etc.) — showcasing
 * inheritance and setting up polymorphic behaviour via toString()/equals().
 */
public abstract class Person {

    // Encapsulated fields — accessed only through getters/setters
    private String name;
    private String email;
    private int age;

    protected Person() {
    }

    protected Person(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Abstract method — forces every subclass to define what "role"
     * it plays in the system. Demonstrates abstraction.
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return "Person{name='" + name + "', email='" + email + "', age=" + age + "}";
    }
}
