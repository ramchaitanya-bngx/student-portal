package com.blackngreen.studentportal;

import java.util.ArrayList;
import java.util.List;

public final class StudentService {

    private static final List<Student> STUDENTS = new ArrayList<>();
    private static int idCounter = 1;

    private StudentService() {
        // Prevent instantiation
    }

    public static void addStudent(Student student) {
        student.setId(idCounter++);
        STUDENTS.add(student);
    }

    public static List<Student> getAllStudents() {
        return new ArrayList<>(STUDENTS);
    }
}
