package com.example;

import org.springframework.stereotype.Component;
import java.time.LocalDate;

/**
 * Certification class representing a student's certification details.
 * Annotated with @Component to enable Spring auto-detection.
 */
@Component
public class Certification {
    private int id;
    private String name;
    private LocalDate dateOfCompletion;

    // Default constructor
    public Certification() {
    }

    // Parameterized constructor
    public Certification(int id, String name, LocalDate dateOfCompletion) {
        this.id = id;
        this.name = name;
        this.dateOfCompletion = dateOfCompletion;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfCompletion() {
        return dateOfCompletion;
    }

    public void setDateOfCompletion(LocalDate dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dateOfCompletion=" + dateOfCompletion +
                '}';
    }
}

