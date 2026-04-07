package com.elearning.courses;

import com.elearning.core.Course;
import com.elearning.interfaces.Enroll;
import com.elearning.interfaces.Certifiable;
import com.elearning.interfaces.Schedulable;

public class OfflineCourse extends Course implements Enroll, Certifiable, Schedulable {
    private String location;
    private double materialFee; // [cite: 561]

    public OfflineCourse(String courseId, String title, int duration, double baseFee, String location, double materialFee) {
        super(courseId, title, duration, baseFee);
        this.location = location;
        this.materialFee = materialFee;
    }

    @Override
    public double calculateFee() {
        // Logic: Includes classroom + materials + instructor cost [cite: 567]
        return baseFee + materialFee + 50.0;
    }

    @Override
    public void enrollStudent(String studentName) {
        System.out.println(studentName + " joined at " + location);
    }

    @Override
    public void enrollStudent(String studentName, String email) {
        System.out.println(studentName + " joined at " + location + ". Confirmation sent to " + email);
    }

    @Override
    public void scheduleClass(String date, String time) {
        System.out.println("Class scheduled at " + location + " on " + date + " at " + time);
    }

    @Override
    public void issueCertificate(String studentName) {
        System.out.println("Certificate issued to " + studentName + " for completing " + getTitle());
    }
}