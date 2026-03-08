package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Main application class to demonstrate Spring Autowiring using @Autowired.
 * Loads the Spring IoC container and retrieves the Student bean.
 */
public class MainApp {
    public static void main(String[] args) {
        // Load Spring ApplicationContext using AnnotationConfigApplicationContext
        // This scans for @Configuration and @ComponentScan annotations
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        System.out.println("=== Spring Autowiring Demo ===\n");
        
        // Retrieve the Student bean from the container
        Student student = context.getBean(Student.class);
        
        // Set student details manually (Certification is already autowired)
        student.setId(1);
        student.setName("John Doe");
        student.setGender("Male");
        
        // Display student details including the injected Certification object
        System.out.println("Student Details:");
        System.out.println("----------------");
        System.out.println("Student ID: " + student.getId());
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student Gender: " + student.getGender());
        System.out.println("\nCertification Details (Injected via @Autowired):");
        System.out.println("------------------------------------------------");
        System.out.println("Certification ID: " + student.getCertification().getId());
        System.out.println("Certification Name: " + student.getCertification().getName());
        System.out.println("Date of Completion: " + student.getCertification().getDateOfCompletion());
        
        System.out.println("\n=== Complete Student Object ===");
        System.out.println(student);
        
        // Close the context
        ((AnnotationConfigApplicationContext) context).close();
    }
}

