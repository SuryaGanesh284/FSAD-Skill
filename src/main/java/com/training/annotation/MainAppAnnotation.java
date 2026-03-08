package com.training.annotation;

import com.training.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Main Application Class - Annotation Configuration
 * Demonstrates loading Spring IoC container using Java-based configuration
 */
public class MainAppAnnotation {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Spring DI - Annotation Configuration Demo");
        System.out.println("========================================\n");
        
        // Load Spring IoC container from Annotation Configuration class
        ApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);
        
        System.out.println("Spring Annotation Container loaded successfully!\n");
        
        // Retrieve Student bean using Constructor Injection
        System.out.println("--- Constructor Injection (Annotation) ---");
        Student studentConstructor = context.getBean("studentConstructor", Student.class);
        studentConstructor.displayInfo();
        
        System.out.println("\n");
        
        // Retrieve Student bean using Setter Injection
        System.out.println("--- Setter Injection (Annotation) ---");
        Student studentSetter = context.getBean("studentSetter", Student.class);
        studentSetter.displayInfo();
        
        System.out.println("\n");
        
        // Retrieve Student bean using Mixed Injection
        System.out.println("--- Mixed Injection (Annotation - Constructor + Setter) ---");
        Student studentMixed = context.getBean("studentMixed", Student.class);
        studentMixed.displayInfo();
        
        System.out.println("\n========================================");
        System.out.println("All beans retrieved successfully!");
        System.out.println("========================================");
        
        // Close the application context
        ((AnnotationConfigApplicationContext) context).close();
    }
}

