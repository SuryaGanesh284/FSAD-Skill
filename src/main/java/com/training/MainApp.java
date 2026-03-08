package com.training;

import com.training.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Main Application Class - Combined Demo
 * Demonstrates both XML and Annotation-based Spring DI
 */
public class MainApp {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   Spring Dependency Injection - Constructor & Setter      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // ==================== XML Configuration ====================
        System.out.println("┌────────────────────────────────────────────────────────────┐");
        System.out.println("│              XML Configuration Demo                        │");
        System.out.println("└────────────────────────────────────────────────────────────┘");
        
        ApplicationContext xmlContext = 
            new ClassPathXmlApplicationContext("applicationContext.xml");
        
        System.out.println("\n✓ Spring XML Container loaded successfully!\n");
        
        // Constructor Injection
        Student xmlStudent1 = xmlContext.getBean("studentConstructor", Student.class);
        System.out.println("▶ Constructor Injection (XML):");
        System.out.println("  " + xmlStudent1);
        
        // Setter Injection
        Student xmlStudent2 = xmlContext.getBean("studentSetter", Student.class);
        System.out.println("\n▶ Setter Injection (XML):");
        System.out.println("  " + xmlStudent2);
        
        // Mixed Injection
        Student xmlStudent3 = xmlContext.getBean("studentMixed", Student.class);
        System.out.println("\n▶ Mixed Injection (XML):");
        System.out.println("  " + xmlStudent3);
        
        ((ClassPathXmlApplicationContext) xmlContext).close();
        
        System.out.println("\n────────────────────────────────────────────────────────────\n");
        
        // ==================== Annotation Configuration ====================
        System.out.println("┌────────────────────────────────────────────────────────────┐");
        System.out.println("│           Annotation Configuration Demo                    │");
        System.out.println("└────────────────────────────────────────────────────────────┘");
        
        ApplicationContext annotationContext = 
            new AnnotationConfigApplicationContext(com.training.annotation.AppConfig.class);
        
        System.out.println("\n✓ Spring Annotation Container loaded successfully!\n");
        
        // Constructor Injection
        Student annotationStudent1 = annotationContext.getBean("studentConstructor", Student.class);
        System.out.println("▶ Constructor Injection (Annotation):");
        System.out.println("  " + annotationStudent1);
        
        // Setter Injection
        Student annotationStudent2 = annotationContext.getBean("studentSetter", Student.class);
        System.out.println("\n▶ Setter Injection (Annotation):");
        System.out.println("  " + annotationStudent2);
        
        // Mixed Injection
        Student annotationStudent3 = annotationContext.getBean("studentMixed", Student.class);
        System.out.println("\n▶ Mixed Injection (Annotation):");
        System.out.println("  " + annotationStudent3);
        
        ((AnnotationConfigApplicationContext) annotationContext).close();
        
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         All Dependency Injection Demos Complete!          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}

