package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class handling Student Enrollments in Courses.
 */
public class EnrollmentService {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final StudentService studentService;
    private final CourseService courseService;

    /**
     * Parameterized constructor injecting StudentService and CourseService.
     */
    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enrolls a student in a course.
     * Validates that both the student and the course exist and are active.
     */
    public Enrollment enrollStudent(String studentId, String courseId) {
        InputValidator.validateRequiredString("Student ID", studentId);
        InputValidator.validateRequiredString("Course ID", courseId);

        // Verify Student exists and is active
        Student student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Enrollment failed: Student is inactive.");
        }

        // Verify Course exists and is active
        Course course = courseService.findCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Enrollment failed: Course is inactive.");
        }

        // Check for duplicate active enrollment
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equalsIgnoreCase(studentId) && 
                e.getCourseId().equalsIgnoreCase(courseId) && 
                e.getStatus() == Enrollment.Status.ACTIVE) {
                throw new InvalidInputException("Student " + studentId + " is already actively enrolled in course " + courseId);
            }
        }

        String id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, LocalDate.now(), Enrollment.Status.ACTIVE);
        enrollments.add(enrollment);
        return enrollment;
    }

    /**
     * Updates the status of an enrollment.
     */
    public void updateEnrollmentStatus(String enrollmentId, Enrollment.Status status) {
        InputValidator.validateRequiredString("Enrollment ID", enrollmentId);
        if (status == null) {
            throw new InvalidInputException("Enrollment status cannot be null.");
        }

        Enrollment enrollment = findEnrollmentById(enrollmentId);
        enrollment.setStatus(status);
    }

    /**
     * Finds an enrollment by ID. Throws EntityNotFoundException if not found.
     */
    public Enrollment findEnrollmentById(String id) {
        for (Enrollment e : enrollments) {
            if (e.getId().equalsIgnoreCase(id.trim())) {
                return e;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + id + " was not found.");
    }

    /**
     * Gets all enrollments for a specific student.
     */
    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        InputValidator.validateRequiredString("Student ID", studentId);
        
        // Ensure student exists (will throw EntityNotFoundException if not)
        studentService.findStudentById(studentId);

        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equalsIgnoreCase(studentId.trim())) {
                result.add(e);
            }
        }
        return result;
    }

    /**
     * Returns a copy of all enrollments in the system.
     */
    public List<Enrollment> listAllEnrollments() {
        return new ArrayList<>(enrollments);
    }
}
