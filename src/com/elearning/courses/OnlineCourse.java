package com.elearning.courses;

import com.elearning.core.Course;
import com.elearning.interfaces.Enroll;
import com.elearning.interfaces.Trackable;

public class OnlineCourse extends Course implements Enroll, Trackable {
    private String platform; // e.g., Zoom, Moodle [cite: 550]

    public OnlineCourse(String courseId, String title, int duration, double baseFee, String platform) {
        super(courseId, title, duration, baseFee);
        this.platform = platform;
    }

    @Override
    public double calculateFee() {
        // Logic: Lower cost per hour + discount for long courses [cite: 556, 557]
        double total = baseFee * 0.8; // 20% discount because it's online
        return (getTitle().length() > 10) ? total * 0.9 : total;
    }

    @Override
    public void enrollStudent(String studentName) {
        System.out.println(studentName + " enrolled via " + platform);
    }

    @Override
    public void enrollStudent(String studentName, String email) {
        System.out.println(studentName + " (" + email + ") enrolled via " + platform);
    }

    @Override
    public void trackProgress(String studentName, int progressPercentage) {
        System.out.println("Progress for " + studentName + ": " + progressPercentage + "%");
    }
}