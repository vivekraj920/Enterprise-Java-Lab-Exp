package com.example.ucs067.studentmanagement;

public class Student {

    private int id;
    private String name;
    private String email;

    // Default constructor: used by Spring when converting JSON to a Student.
    public Student() {
    }

    // Parameterized constructor: used to create Student objects manually.
    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}
