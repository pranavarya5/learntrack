package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

/**
 * Main class running the interactive console user interface for LearnTrack.
 */
public class Main {
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Seed initial mock data for easier testing
        seedInitialData();

        System.out.println("================================================");
        System.out.println("   Welcome to LearnTrack Management System!   ");
        System.out.println("================================================");

        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = readIntegerInput("Enter choice (1-4): ");
                switch (choice) {
                    case 1:
                        handleStudentMenu();
                        break;
                    case 2:
                        handleCourseMenu();
                        break;
                    case 3:
                        handleEnrollmentMenu();
                        break;
                    case 4:
                        System.out.println("\nThank you for using LearnTrack. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please enter a number between 1 and 4.");
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
    }

    // ==========================================
    // STUDENT MANAGEMENT
    // ==========================================
    private static void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            try {
                System.out.println("\n--- STUDENT MANAGEMENT ---");
                System.out.println("1. Add Student (With Email)");
                System.out.println("2. Add Student (Without Email)");
                System.out.println("3. View All Students");
                System.out.println("4. Search Student by ID");
                System.out.println("5. Deactivate Student");
                System.out.println("6. Activate Student");
                System.out.println("7. Back to Main Menu");
                
                int choice = readIntegerInput("Enter choice (1-7): ");
                switch (choice) {
                    case 1: {
                        System.out.print("Enter First Name: ");
                        String fn = scanner.nextLine().trim();
                        System.out.print("Enter Last Name: ");
                        String ln = scanner.nextLine().trim();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine().trim();
                        System.out.print("Enter Batch Name: ");
                        String batch = scanner.nextLine().trim();
                        Student student = studentService.addStudent(fn, ln, email, batch);
                        System.out.println("\nSuccess: Student added with ID: " + student.getId());
                        break;
                    }
                    case 2: {
                        System.out.print("Enter First Name: ");
                        String fn = scanner.nextLine().trim();
                        System.out.print("Enter Last Name: ");
                        String ln = scanner.nextLine().trim();
                        System.out.print("Enter Batch Name: ");
                        String batch = scanner.nextLine().trim();
                        // Overloaded method call:
                        Student student = studentService.addStudent(fn, ln, batch);
                        System.out.println("\nSuccess: Student added with ID: " + student.getId() + " (No email provided)");
                        break;
                    }
                    case 3: {
                        List<Student> list = studentService.listStudents();
                        if (list.isEmpty()) {
                            System.out.println("\nNo students registered yet.");
                        } else {
                            System.out.println("\n--- Registered Students ---");
                            System.out.printf("%-8s | %-35s | %-25s | %-12s | %-6s\n", "ID", "Display Name (Polymorphic)", "Email", "Batch", "Active");
                            System.out.println("-------------------------------------------------------------------------------------------------");
                            for (Student s : list) {
                                System.out.printf("%-8s | %-35s | %-25s | %-12s | %-6b\n",
                                        s.getId(), s.getDisplayName(), s.getEmail(), s.getBatch(), s.isActive());
                            }
                        }
                        break;
                    }
                    case 4: {
                        System.out.print("Enter Student ID to Search: ");
                        String id = scanner.nextLine().trim();
                        Student s = studentService.findStudentById(id);
                        System.out.println("\nStudent Found:");
                        System.out.println("  ID:           " + s.getId());
                        System.out.println("  Full Name:    " + s.getFirstName() + " " + s.getLastName());
                        System.out.println("  Display Name: " + s.getDisplayName());
                        System.out.println("  Email:        " + s.getEmail());
                        System.out.println("  Batch:        " + s.getBatch());
                        System.out.println("  Active:       " + s.isActive());
                        break;
                    }
                    case 5: {
                        System.out.print("Enter Student ID to Deactivate: ");
                        String id = scanner.nextLine().trim();
                        studentService.deactivateStudent(id);
                        System.out.println("\nSuccess: Student " + id + " has been deactivated.");
                        break;
                    }
                    case 6: {
                        System.out.print("Enter Student ID to Activate: ");
                        String id = scanner.nextLine().trim();
                        studentService.activateStudent(id);
                        System.out.println("\nSuccess: Student " + id + " has been activated.");
                        break;
                    }
                    case 7:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Enter 1-7.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("\nValidation Error: " + e.getMessage());
            }
        }
    }

    // ==========================================
    // COURSE MANAGEMENT
    // ==========================================
    private static void handleCourseMenu() {
        boolean back = false;
        while (!back) {
            try {
                System.out.println("\n--- COURSE MANAGEMENT ---");
                System.out.println("1. Add Course");
                System.out.println("2. View All Courses");
                System.out.println("3. Activate Course");
                System.out.println("4. Deactivate Course");
                System.out.println("5. Back to Main Menu");

                int choice = readIntegerInput("Enter choice (1-5): ");
                switch (choice) {
                    case 1: {
                        System.out.print("Enter Course Name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter Course Description: ");
                        String desc = scanner.nextLine().trim();
                        int duration = readIntegerInput("Enter Duration (Weeks): ");
                        Course course = courseService.addCourse(name, desc, duration);
                        System.out.println("\nSuccess: Course created with ID: " + course.getId());
                        break;
                    }
                    case 2: {
                        List<Course> list = courseService.listCourses();
                        if (list.isEmpty()) {
                            System.out.println("\nNo courses registered yet.");
                        } else {
                            System.out.println("\n--- Registered Courses ---");
                            System.out.printf("%-8s | %-25s | %-12s | %-6s | %-40s\n", "ID", "Course Name", "Duration", "Active", "Description");
                            System.out.println("----------------------------------------------------------------------------------------------------------------");
                            for (Course c : list) {
                                System.out.printf("%-8s | %-25s | %-2d weeks   | %-6b | %-40s\n",
                                        c.getId(), c.getCourseName(), c.getDurationInWeeks(), c.isActive(), c.getDescription());
                            }
                        }
                        break;
                    }
                    case 3: {
                        System.out.print("Enter Course ID to Activate: ");
                        String id = scanner.nextLine().trim();
                        courseService.activateCourse(id);
                        System.out.println("\nSuccess: Course " + id + " activated.");
                        break;
                    }
                    case 4: {
                        System.out.print("Enter Course ID to Deactivate: ");
                        String id = scanner.nextLine().trim();
                        courseService.deactivateCourse(id);
                        System.out.println("\nSuccess: Course " + id + " deactivated.");
                        break;
                    }
                    case 5:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Enter 1-5.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("\nValidation Error: " + e.getMessage());
            }
        }
    }

    // ==========================================
    // ENROLLMENT MANAGEMENT
    // ==========================================
    private static void handleEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            try {
                System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
                System.out.println("1. Enroll Student in a Course");
                System.out.println("2. View Student's Enrollments");
                System.out.println("3. Update Enrollment Status");
                System.out.println("4. View All Enrollments");
                System.out.println("5. Back to Main Menu");

                int choice = readIntegerInput("Enter choice (1-5): ");
                switch (choice) {
                    case 1: {
                        System.out.print("Enter Student ID: ");
                        String studentId = scanner.nextLine().trim();
                        System.out.print("Enter Course ID: ");
                        String courseId = scanner.nextLine().trim();
                        
                        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
                        System.out.println("\nSuccess: Enrollment completed. ID: " + enrollment.getId());
                        break;
                    }
                    case 2: {
                        System.out.print("Enter Student ID: ");
                        String studentId = scanner.nextLine().trim();
                        
                        // Just checking if student exists (will throw if not found)
                        Student s = studentService.findStudentById(studentId);
                        List<Enrollment> list = enrollmentService.getEnrollmentsByStudent(studentId);
                        
                        System.out.println("\nEnrollments for " + s.getDisplayName() + ":");
                        if (list.isEmpty()) {
                            System.out.println("No enrollments found for this student.");
                        } else {
                            System.out.printf("%-10s | %-10s | %-12s | %-12s\n", "Enroll ID", "Course ID", "Status", "Enroll Date");
                            System.out.println("-------------------------------------------------------------");
                            for (Enrollment e : list) {
                                System.out.printf("%-10s | %-10s | %-12s | %-12s\n",
                                        e.getId(), e.getCourseId(), e.getStatus(), e.getEnrollmentDate());
                            }
                        }
                        break;
                    }
                    case 3: {
                        System.out.print("Enter Enrollment ID: ");
                        String enrollId = scanner.nextLine().trim();
                        
                        System.out.println("Select Status:");
                        System.out.println("1. ACTIVE");
                        System.out.println("2. COMPLETED");
                        System.out.println("3. CANCELLED");
                        int statusOption = readIntegerInput("Choice (1-3): ");
                        
                        Enrollment.Status newStatus;
                        switch (statusOption) {
                            case 1:
                                newStatus = Enrollment.Status.ACTIVE;
                                break;
                            case 2:
                                newStatus = Enrollment.Status.COMPLETED;
                                break;
                            case 3:
                                newStatus = Enrollment.Status.CANCELLED;
                                break;
                            default:
                                throw new InvalidInputException("Invalid status choice.");
                        }
                        
                        enrollmentService.updateEnrollmentStatus(enrollId, newStatus);
                        System.out.println("\nSuccess: Enrollment " + enrollId + " updated to " + newStatus);
                        break;
                    }
                    case 4: {
                        List<Enrollment> list = enrollmentService.listAllEnrollments();
                        if (list.isEmpty()) {
                            System.out.println("\nNo enrollments recorded yet.");
                        } else {
                            System.out.println("\n--- All System Enrollments ---");
                            System.out.printf("%-10s | %-10s | %-10s | %-12s | %-12s\n", "Enroll ID", "Student ID", "Course ID", "Status", "Enroll Date");
                            System.out.println("-------------------------------------------------------------------------");
                            for (Enrollment e : list) {
                                System.out.printf("%-10s | %-10s | %-10s | %-12s | %-12s\n",
                                        e.getId(), e.getStudentId(), e.getCourseId(), e.getStatus(), e.getEnrollmentDate());
                            }
                        }
                        break;
                    }
                    case 5:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Enter 1-5.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("\nValidation Error: " + e.getMessage());
            }
        }
    }

    // ==========================================
    // HELPERS & MOCK DATA
    // ==========================================
    private static int readIntegerInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }

    private static void seedInitialData() {
        // Seed Students
        studentService.addStudent("Alice", "Smith", "alice.smith@example.com", "Java-Cohort-1");
        studentService.addStudent("Bob", "Jones", "Frontend-Cohort-2"); // overloaded (without email)
        studentService.addStudent("Charlie", "Brown", "charlie.brown@example.com", "DevOps-Cohort-1");

        // Seed Courses
        courseService.addCourse("Java Basics", "Introduction to Core Java programming", 8);
        courseService.addCourse("Web Development", "HTML, CSS, JS, and React fundamentals", 12);
        courseService.addCourse("DevOps Basics", "Docker, CI/CD, and Cloud deployment", 6);

        // Seed an inactive course to demonstrate validation
        Course inactive = courseService.addCourse("Legacy Cobol", "Old COBOL patterns", 16);
        courseService.deactivateCourse(inactive.getId());

        // Seed an Enrollment
        enrollmentService.enrollStudent("STU1001", "CRS101");
    }
}
