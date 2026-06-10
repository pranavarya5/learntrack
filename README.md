# LearnTrack: Student & Course Management System

LearnTrack is a Core Java console application that enables administrators to manage Students, Courses, and Course Enrollments. The project is designed to showcase fundamental Java concepts, OOP principles, and clean modular code.

---

## Features
* **Student Management**: Add students (demonstrating constructor overloading for email addresses), view lists (utilizing polymorphism for display names), search by ID, and deactivate records.
* **Course Management**: Add courses, view all courses, and toggle active status.
* **Enrollment Management**: Enroll active students in active courses, view enrollments for a student, and update enrollment statuses (Active, Completed, Cancelled).
* **Robust UI & Input Validation**: Interactive menu-driven console with input validation and exception catching to prevent crashes.

---

## Project Structure
```text
learntrack/
│
├── README.md                      # Project overview & running instructions
│
├── docs/
│   ├── Setup_Instructions.md      # JDK installation and HelloWorld tutorial
│   ├── JVM_Basics.md              # JDK vs JRE vs JVM and Bytecode explanations
│   └── Design_Notes.md            # Discussion on ArrayList, statics, and inheritance
│
└── src/
    └── main/
        └── java/
            └── com/
                └── airtribe/
                    └── learntrack/
                        ├── entity/        # Model classes (Person, Student, Course, etc.)
                        ├── service/       # Business logic (StudentService, CourseService, etc.)
                        ├── exception/     # Custom runtime exceptions
                        ├── util/          # Static utilities (IdGenerator, InputValidator)
                        └── ui/            # App entry point & CLI loops (Main.java)
```

---

## Class Diagram

```mermaid
classDiagram
    class Person {
        -String id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +isActive() boolean
        +setActive(boolean)
        +getDisplayName() String
    }
    class Trainer {
        -String specialization
        +getDisplayName() String
    }
    class Course {
        -String id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +isActive() boolean
        +setActive(boolean)
    }
    class Enrollment {
        -String id
        -String studentId
        -String courseId
        -LocalDate enrollmentDate
        -Status status
    }
    class Status {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    Person <|-- Student : extends
    Person <|-- Trainer : extends
    Enrollment +-- Status : inner enum

    class StudentService {
        -List~Student~ students
        +addStudent() Student
        +findStudentById(String) Student
        +listStudents() List~Student~
        +deactivateStudent(String)
        +activateStudent(String)
    }
    class CourseService {
        -List~Course~ courses
        +addCourse() Course
        +findCourseById(String) Course
        +listCourses() List~Course~
        +deactivateCourse(String)
        +activateCourse(String)
    }
    class EnrollmentService {
        -List~Enrollment~ enrollments
        -StudentService studentService
        -CourseService courseService
        +enrollStudent(String, String) Enrollment
        +updateEnrollmentStatus(String, Status)
        +getEnrollmentsByStudent(String) List~Enrollment~
    }

    EnrollmentService --> StudentService : depends on
    EnrollmentService --> CourseService : depends on
    EnrollmentService o-- Enrollment : manages
    StudentService o-- Student : manages
    CourseService o-- Course : manages
```

---

## How to Compile and Run

Make sure you have JDK installed (recommended: **JDK 26**). Run the following commands from the root directory of the project:

### 1. Compile
```powershell
# Create bin folder if it does not exist
mkdir bin -ErrorAction SilentlyContinue

# Compile all source files
& "C:\Program Files\Java\jdk-26.0.1\bin\javac.exe" -d bin src/main/java/com/airtribe/learntrack/exception/*.java src/main/java/com/airtribe/learntrack/util/*.java src/main/java/com/airtribe/learntrack/entity/*.java src/main/java/com/airtribe/learntrack/service/*.java src/main/java/com/airtribe/learntrack/ui/*.java
```

### 2. Run
```powershell
& "C:\Program Files\Java\jdk-26.0.1\bin\java.exe" -cp bin com.airtribe.learntrack.ui.Main
```
This launches the CLI, where you can interactively manage students, courses, and enrollments.

<!-- Pull Request Submission -->
