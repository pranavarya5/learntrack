package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class handling Course operations.
 * Demonstrates basic CRUD logic using ArrayList.
 */
public class CourseService {
    private final List<Course> courses = new ArrayList<>();

    /**
     * Adds a new course.
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        InputValidator.validateRequiredString("Course Name", courseName);
        InputValidator.validateRequiredString("Description", description);
        InputValidator.validatePositiveInteger("Duration (Weeks)", durationInWeeks);

        String id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks, true);
        courses.add(course);
        return course;
    }

    /**
     * Finds a course by ID. Throws EntityNotFoundException if not found.
     */
    public Course findCourseById(String id) {
        InputValidator.validateRequiredString("Course ID", id);
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(id.trim())) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " was not found.");
    }

    /**
     * Returns a copy of all courses.
     */
    public List<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Deactivates a course.
     */
    public void deactivateCourse(String id) {
        Course course = findCourseById(id);
        course.setActive(false);
    }

    /**
     * Activates a course.
     */
    public void activateCourse(String id) {
        Course course = findCourseById(id);
        course.setActive(true);
    }

    /**
     * Updates an existing course's details.
     */
    public void updateCourse(String id, String courseName, String description, int durationInWeeks) {
        Course course = findCourseById(id);

        InputValidator.validateRequiredString("Course Name", courseName);
        InputValidator.validateRequiredString("Description", description);
        InputValidator.validatePositiveInteger("Duration (Weeks)", durationInWeeks);

        course.setCourseName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);
    }
}
