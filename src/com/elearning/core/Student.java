package com.elearning.core; // Line 1: Must match your folder

import java.util.ArrayList; // REQUIRED: To use ArrayList
import java.util.List;      // REQUIRED: To use the List interface

public class Student {
    // Attributes (Encapsulation)
    private String studentId;
    private String name;
    private List<Course> enrolledCourses; // List of Course objects

    // Constructor
    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.enrolledCourses = new ArrayList<>(); // Initialize the collection
    }

    // Method to enroll a student into a course
    public void enroll(Course course) {
        enrolledCourses.add(course);
        System.out.println(name + " has successfully enrolled in: " + course.getTitle());
    }

    // Method to view all enrolled courses
    public void viewCourses() {
        System.out.println("Enrolled Courses for " + name + ":");
        for (Course c : enrolledCourses) {
            c.displayCourseDetails(); // Calls the method from the Course class
        }
    }
}