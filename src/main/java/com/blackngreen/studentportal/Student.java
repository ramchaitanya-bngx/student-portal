package com.blackngreen.studentportal;

public class Student {

    private int id;
    private String name;
    private String email;
    private String course;

    // Required by Sonar: hide implicit public constructor if utility (not needed here)
    public Student() {
    }

    // ✅ ADD THIS CONSTRUCTOR
    public Student(String name, String email, String course) {
        this.name = name;
        this.email = email;
        this.course = course;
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

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }
}
