package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class handling Student operations.
 * Demonstrates basic CRUD logic using ArrayList.
 */
public class StudentService {
    private final List<Student> students = new ArrayList<>();

    /**
     * Adds a student with full information (including email).
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        InputValidator.validateRequiredString("First Name", firstName);
        InputValidator.validateRequiredString("Last Name", lastName);
        InputValidator.validateEmail(email);
        InputValidator.validateRequiredString("Batch", batch);

        String id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        students.add(student);
        return student;
    }

    /**
     * Overloaded method: Adds a student without email.
     */
    public Student addStudent(String firstName, String lastName, String batch) {
        InputValidator.validateRequiredString("First Name", firstName);
        InputValidator.validateRequiredString("Last Name", lastName);
        InputValidator.validateRequiredString("Batch", batch);

        String id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        students.add(student);
        return student;
    }

    /**
     * Finds a student by ID. Throws EntityNotFoundException if not found.
     */
    public Student findStudentById(String id) {
        InputValidator.validateRequiredString("Student ID", id);
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id.trim())) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " was not found.");
    }

    /**
     * Returns a copy of all students.
     */
    public List<Student> listStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Deactivates a student by setting active status to false.
     */
    public void deactivateStudent(String id) {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    /**
     * Activates a student.
     */
    public void activateStudent(String id) {
        Student student = findStudentById(id);
        student.setActive(true);
    }

    /**
     * Updates an existing student's information.
     */
    public void updateStudent(String id, String firstName, String lastName, String email, String batch) {
        Student student = findStudentById(id);
        
        InputValidator.validateRequiredString("First Name", firstName);
        InputValidator.validateRequiredString("Last Name", lastName);
        InputValidator.validateEmail(email);
        InputValidator.validateRequiredString("Batch", batch);

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }
}
