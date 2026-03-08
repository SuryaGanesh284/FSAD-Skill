package com.training.xml;

import com.training.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Main Application Class - XML Configuration
 * Demonstrates loading Spring IoC container using XML configuration
 */
public class MainAppXML {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Spring DI - XML Configuration Demo");
        System.out.println("========================================\n");
        
        // Load Spring IoC container from XML configuration file
        ApplicationContext context = 
            new ClassPathXmlApplicationContext("applicationContext.xml");
        
        System.out.println("Spring XML Container loaded successfully!\n");
        
        // Retrieve Student bean using Constructor Injection
        System.out.println("--- Constructor Injection ---");
        Student studentConstructor = (Student) context.getBean("studentConstructor");
        studentConstructor.displayInfo();
        
        System.out.println("\n");
        
        // Retrieve Student bean using Setter Injection
        System.out.println("--- Setter Injection ---");
        Student studentSetter = (Student) context.getBean("studentSetter");
        studentSetter.displayInfo();
        
        System.out.println("\n");
        
        // Retrieve Student bean using Mixed Injection
        System.out.println("--- Mixed Injection (Constructor + Setter) ---");
        Student studentMixed = (Student) context.getBean("studentMixed");
        studentMixed.displayInfo();
        
        System.out.println("\n========================================");
        System.out.println("All beans retrieved successfully!");
        System.out.println("========================================");
        
        // Close the application context
        ((ClassPathXmlApplicationContext) context).close();
    }
}

