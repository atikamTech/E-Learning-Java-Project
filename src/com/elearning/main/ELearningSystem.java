package com.elearning.main;

// Importing everything we built
import com.elearning.core.*;
import com.elearning.courses.*;
import com.elearning.interfaces.*;

public class ELearningSystem {
    public static void main(String[] args) {
        try {
            // 1. Create Course Objects (Polymorphism) [cite: 586, 601]
            Course javaOnline = new OnlineCourse("CS101", "Advanced Java", 40, 500.0, "Zoom");
            Course sqlOffline = new OfflineCourse("DB202", "SQL Database", 30, 800.0, "Lab A", 150.0);

            // 2. Create Students [cite: 603]
            Student student1 = new Student("S001", "Atika");
            Student student2 = new Student("S002", "Ali");

            // 3. Enroll Students [cite: 605]
            student1.enroll(javaOnline);
            student2.enroll(sqlOffline);

            System.out.println("\n--- Processing Course Actions ---");

            // 4. Demonstrate Online Features (Casting to use Interface methods) [cite: 606]
            if (javaOnline instanceof OnlineCourse) {
                OnlineCourse online = (OnlineCourse) javaOnline;
                online.trackProgress("Atika", 75);
            }

            // 5. Demonstrate Offline Features [cite: 607, 608]
            if (sqlOffline instanceof OfflineCourse) {
                OfflineCourse offline = (OfflineCourse) sqlOffline;
                offline.scheduleClass("2026-05-10", "10:00 AM");
                offline.issueCertificate("Ali");
            }

            System.out.println("\n--- Fee Calculations (Dynamic Selection) ---");

            // 6. Calculate Fees Dynamically
            System.out.println(javaOnline.getTitle() + " Total Fee: $" + javaOnline.calculateFee());
            System.out.println(sqlOffline.getTitle() + " Total Fee: $" + sqlOffline.calculateFee());

            System.out.println("\n--- Student Portfolios ---");
            student1.viewCourses();
            student2.viewCourses();

        } catch (Exception e) {
            // 7. Handle Exceptions
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}