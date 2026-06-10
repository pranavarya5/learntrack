package com.airtribe.learntrack.entity;

import java.time.LocalDate;

/**
 * Represents a Course Enrollment in the system.
 * Connects a Student and a Course with a status and date.
 */
public class Enrollment {

    /**
     * Enumerates the possible states of an enrollment.
     */
    public enum Status {
        ACTIVE,
        COMPLETED,
        CANCELLED
    }

    private String id;
    private String studentId;
    private String courseId;
    private LocalDate enrollmentDate;
    private Status status;

    /**
     * Parameterized constructor.
     */
    public Enrollment(String id, String studentId, String courseId, LocalDate enrollmentDate, Status status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id='" + id + '\'' +
                ", studentId='" + studentId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", enrollmentDate=" + enrollmentDate +
                ", status=" + status +
                '}';
    }
}
