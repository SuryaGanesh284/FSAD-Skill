package com.training.annotation;

import com.training.model.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Java-based Spring Configuration Class
 * Demonstrates Annotation-based Dependency Injection
 */
@Configuration
public class AppConfig {
    
    /**
     * Constructor Injection using @Bean
     * Values are injected through the constructor
     */
    @Bean
    public Student studentConstructor() {
        // Constructor Injection - all values passed through constructor
        return new Student("STU101", "Alice Brown", "Data Science", 1);
    }
    
    /**
     * Setter Injection using @Bean
     * First creates bean using default constructor, then sets values via setters
     */
    @Bean
    public Student studentSetter() {
        // Create instance using default constructor
        Student student = new Student();
        // Set values using setter methods (Setter Injection)
        student.setStudentId("STU102");
        student.setName("Charlie Wilson");
        student.setCourse("Machine Learning");
        student.setYear(2);
        return student;
    }
    
    /**
     * Mixed Injection - Constructor + Setter
     * Uses constructor for some fields, setters for others
     */
    @Bean
    public Student studentMixed() {
        // Constructor injection for studentId and name
        Student student = new Student("STU103", "Diana Lee");
        // Setter injection for course and year
        student.setCourse("Artificial Intelligence");
        student.setYear(3);
        return student;
    }
}

