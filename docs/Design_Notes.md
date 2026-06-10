# Design Notes - LearnTrack System

This document outlines key technical decisions and design choices made during the development of the LearnTrack Student & Course Management System.

---

## 1. Why ArrayList Was Used Instead of Standard Arrays

In this project, `java.util.ArrayList` was chosen as the primary collection for storing Students, Courses, and Enrollments rather than standard fixed-size arrays (`Type[]`). Here is the reasoning:

* **Dynamic Sizing**: A standard Java array is fixed-size; once initialized, its capacity cannot be changed. In a management system, we cannot predict how many students or courses will be added over time. `ArrayList` manages dynamic resizing internally, expanding its capacity automatically.
* **Simplified Operations**: Standard arrays require manual tracking of indices, finding the next empty slot, or shifting elements when a record is deleted or updated. `ArrayList` provides built-in methods like `add()`, `size()`, `get()`, and `remove()` which make operations cleaner and less error-prone.
* **In-Memory Flexibility**: Since data is stored in memory, `ArrayList` serves as an ideal mock database structure, allowing O(1) random access by index and easy iteration using enhanced for-loops.

---

## 2. Static Members: Where and Why They Were Used

Static members belong to the class itself rather than individual object instances. In LearnTrack, static members were used in two main areas:

### A. ID Generation (`com.airtribe.learntrack.util.IdGenerator`)
* **Static Fields**: `studentCounter`, `courseCounter`, etc.
* **Static Methods**: `getNextStudentId()`, `getNextCourseId()`, etc.
* **Rationale**: We need a single, shared source of truth to track the next ID count. If these counters were instance-based, every time we created an `IdGenerator` object, the counter would reset or be isolated, resulting in duplicate IDs. Making them `static` guarantees a globally unique, incrementing sequence across the entire lifecycle of the application.

### B. Validation Logic (`com.airtribe.learntrack.util.InputValidator`)
* **Static Methods**: `validateEmail()`, `validateRequiredString()`, etc.
* **Rationale**: Input validation is a stateless utility. It doesn't need to maintain its own internal state or instance variables. Making these methods `static` allows us to call them directly (e.g., `InputValidator.validateEmail(...)`) without the overhead of instantiating an validator object first.

---

## 3. Inheritance: Design and Benefits

Inheritance is demonstrated in the `Person` hierarchy:

```
         +-----------------------+
         |        Person         |  <--- Base class (holds common fields & getDisplayName())
         +-----------------------+
                     ^
                     |
         +-----------+-----------+
         |                       |
+-----------------+     +-----------------+
|     Student     |     |     Trainer     |  <--- Specialized child classes
+-----------------+     +-----------------+
```

### Where It Was Used
* **`Person`**: Holds fields common to all human actors (`id`, `firstName`, `lastName`, `email`) and a baseline method `getDisplayName()`.
* **`Student`**: Extends `Person` and adds student-specific attributes (`batch`, `active`). Overrides `getDisplayName()` to append batch details.
* **`Trainer`**: Extends `Person` and adds trainer-specific attributes (`specialization`). Overrides `getDisplayName()` to include domain specialties.

### What Was Gained
* **Code Reusability**: Fields like `firstName`, `lastName`, and `email` along with their getters and setters are written and tested once in `Person`. `Student` and `Trainer` automatically inherit these fields, avoiding code duplication.
* **Polymorphism & Extensibility**: The UI layer can invoke `getDisplayName()` on any object of type `Person` (whether it's a `Student` or a `Trainer`), and Java will automatically bind to the correct overridden subclass method at runtime.
* **Logical Domain Modeling**: It mirrors real-world relationships. A student is a person, and a trainer is a person, which makes the codebase highly intuitive to read and extend.
