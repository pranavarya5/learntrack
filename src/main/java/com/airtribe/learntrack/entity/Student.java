package com.airtribe.learntrack.entity;

/**
 * Represents a Student in the system.
 * Inherits from Person. Demonstrates constructor overloading, super, and method overriding.
 */
public class Student extends Person {
    private String batch;
    private boolean active;

    /**
     * Fully parameterized constructor.
     */
    public Student(String id, String firstName, String lastName, String email, String batch, boolean active) {
        super(id, firstName, lastName, email); // Calling base constructor
        this.batch = batch;
        this.active = active;
    }

    /**
     * Overloaded constructor: Defaults to active = true.
     */
    public Student(String id, String firstName, String lastName, String email, String batch) {
        this(id, firstName, lastName, email, batch, true);
    }

    /**
     * Overloaded constructor: Allows creating a Student without an email (defaults to empty string).
     */
    public Student(String id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, "", batch, true);
    }

    // Getters and Setters
    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Overrides the getDisplayName method from Person.
     * Demonstrates polymorphism.
     */
    @Override
    public String getDisplayName() {
        return "[Student] " + super.getDisplayName() + " (Batch: " + batch + ", Active: " + active + ")";
    }
}
