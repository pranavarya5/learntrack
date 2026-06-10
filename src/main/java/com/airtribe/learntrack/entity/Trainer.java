package com.airtribe.learntrack.entity;

/**
 * Represents a Trainer in the system.
 * Inherits from Person.
 */
public class Trainer extends Person {
    private String specialization;

    public Trainer(String id, String firstName, String lastName, String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    /**
     * Overrides the getDisplayName method from Person.
     */
    @Override
    public String getDisplayName() {
        return "[Trainer] " + super.getDisplayName() + " (Specialization: " + specialization + ")";
    }
}
