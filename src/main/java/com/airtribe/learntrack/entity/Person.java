package com.airtribe.learntrack.entity;

/**
 * Represents a base class for any person in the LearnTrack system.
 * Demonstrates encapsulation and inheritance.
 */
public class Person {
    private String id;
    private String firstName;
    private String lastName;
    private String email;

    /**
     * Parameterized constructor.
     */
    public Person(String id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getters and Setters (Encapsulation)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a user-friendly display name.
     * Demonstrates simple polymorphism/method overriding in child classes.
     */
    public String getDisplayName() {
        return firstName + " " + lastName;
    }
}
