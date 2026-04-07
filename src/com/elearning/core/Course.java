package com.elearning.core; // Line 1

import com.elearning.interfaces.*; // Line 2

public abstract class Course {
    private String courseId; // Use 'courseId' exactly
    private String title;
    private int duration;
    protected double baseFee;

    public Course(String courseId, String title, int duration, double baseFee) {
        this.courseId = courseId; // This must match the private variable above
        this.title = title;
        this.duration = duration;
        this.baseFee = baseFee;
    }

    public abstract double calculateFee();

    public void displayCourseDetails() {
        System.out.println("ID: " + courseId + " | Title: " + title + " | Duration: " + duration + " hrs");
    }

    public String getTitle() { return title; }
}