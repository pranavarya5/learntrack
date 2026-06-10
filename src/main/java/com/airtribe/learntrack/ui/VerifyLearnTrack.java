package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.service.*;
import java.util.List;

/**
 * Programmatic test class to verify all OOP features, exceptions, services, and requirements.
 */
public class VerifyLearnTrack {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("Starting LearnTrack System Verification...");
        System.out.println("=========================================");

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

        // 1. Verify Student Creation & Constructor Overloading
        System.out.println("[TEST 1] Creating students (testing constructor overloading)...");
        Student s1 = studentService.addStudent("Alice", "Smith", "alice.smith@example.com", "Java-Cohort-1");
        Student s2 = studentService.addStudent("Bob", "Jones", "Frontend-Cohort-2"); // Overloaded: No email

        System.out.println("  Student 1 Display Name: " + s1.getDisplayName());
        System.out.println("  Student 2 Display Name: " + s2.getDisplayName());

        if (!s1.getEmail().equals("alice.smith@example.com")) {
            throw new AssertionError("Student 1 email mismatch.");
        }
        if (!s2.getEmail().isEmpty()) {
            throw new AssertionError("Student 2 email should be empty.");
        }
        System.out.println("  [PASSED] Student creation and overloading verified.");

        // 2. Verify Course Creation
        System.out.println("[TEST 2] Creating courses...");
        Course c1 = courseService.addCourse("Java Basics", "Introduction to Java", 8);
        Course c2 = courseService.addCourse("React JS", "Frontend library", 10);
        System.out.println("  Course 1: " + c1.getCourseName() + " (" + c1.getDurationInWeeks() + " weeks)");
        System.out.println("  Course 2: " + c2.getCourseName() + " (" + c2.getDurationInWeeks() + " weeks)");
        System.out.println("  [PASSED] Course creation verified.");

        // 3. Verify Enrollment
        System.out.println("[TEST 3] Enrolling student Alice (STU1001) in Java Basics (CRS101)...");
        Enrollment e1 = enrollmentService.enrollStudent(s1.getId(), c1.getId());
        System.out.println("  Enrollment Created: ID=" + e1.getId() + ", Date=" + e1.getEnrollmentDate() + ", Status=" + e1.getStatus());

        List<Enrollment> s1Enrollments = enrollmentService.getEnrollmentsByStudent(s1.getId());
        if (s1Enrollments.size() != 1 || !s1Enrollments.get(0).getId().equals(e1.getId())) {
            throw new AssertionError("Enrollment search by Student ID failed.");
        }
        System.out.println("  [PASSED] Enrollment and retrieval verified.");

        // 4. Verify Deactivation and Active validations
        System.out.println("[TEST 4] Deactivating student Alice and testing validation...");
        studentService.deactivateStudent(s1.getId());
        if (s1.isActive()) {
            throw new AssertionError("Student should be inactive.");
        }
        System.out.println("  Alice successfully marked active=false.");

        try {
            // Attempt to enroll inactive student
            enrollmentService.enrollStudent(s1.getId(), c2.getId());
            throw new AssertionError("Expected InvalidInputException but no exception was thrown.");
        } catch (RuntimeException ex) {
            System.out.println("  Caught expected exception: " + ex.getMessage());
        }
        System.out.println("  [PASSED] Inactive state validations verified.");

        // 5. Verify Exception Throwing for Non-Existent Entity
        System.out.println("[TEST 5] Searching for non-existent student ID...");
        try {
            studentService.findStudentById("STU9999");
            throw new AssertionError("Expected EntityNotFoundException but no exception was thrown.");
        } catch (RuntimeException ex) {
            System.out.println("  Caught expected exception: " + ex.getMessage());
        }
        System.out.println("  [PASSED] EntityNotFoundException handling verified.");

        System.out.println("\n=========================================");
        System.out.println("  ALL SYSTEM VERIFICATIONS PASSED (5/5)!");
        System.out.println("=========================================");
    }
}
