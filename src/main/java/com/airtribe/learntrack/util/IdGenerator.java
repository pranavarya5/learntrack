package com.airtribe.learntrack.util;

/**
 * Utility class to generate auto-incrementing custom IDs for Student, Course, Trainer, and Enrollment.
 * Demonstrates the use of static fields and static methods.
 */
public class IdGenerator {
    private static int studentCounter = 1000;
    private static int courseCounter = 100;
    private static int enrollmentCounter = 5000;
    private static int trainerCounter = 2000;

    // Private constructor to prevent instantiation
    private IdGenerator() {}

    /**
     * Generates a unique Student ID (e.g., STU1001)
     */
    public static String getNextStudentId() {
        return "STU" + (++studentCounter);
    }

    /**
     * Generates a unique Course ID (e.g., CRS101)
     */
    public static String getNextCourseId() {
        return "CRS" + (++courseCounter);
    }

    /**
     * Generates a unique Enrollment ID (e.g., ENR5001)
     */
    public static String getNextEnrollmentId() {
        return "ENR" + (++enrollmentCounter);
    }

    /**
     * Generates a unique Trainer ID (e.g., TRN2001)
     */
    public static String getNextTrainerId() {
        return "TRN" + (++trainerCounter);
    }
}
