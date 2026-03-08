# Spring Autowiring Demo - Skill 5

This project demonstrates Spring Autowiring using the `@Autowired` annotation.

## Overview

This is a college application that maintains student information along with their certification details. The Student object contains a Certification object, which is automatically injected by Spring using the `@Autowired` annotation.

## Project Structure

```
Skill - 5/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           ├── AppConfig.java        # Java configuration class
│       │           ├── Certification.java    # Certification component
│       │           ├── MainApp.java          # Main application
│       │           └── Student.java          # Student component with @Autowired
│       └── resources/
├── .gitignore
├── README.md
└── TODO.md
```

## Components

### 1. Certification.java
- Fields: id, name, dateOfCompletion
- Annotated with `@Component` for Spring detection

### 2. Student.java
- Fields: id, name, gender, certification
- Annotated with `@Component`
- Uses `@Autowired` on the certification field to automatically inject the Certification object

### 3. AppConfig.java
- Uses `@Configuration` to define beans
- Uses `@ComponentScan` to scan for components in "com.example" package

### 4. MainApp.java
- Loads Spring IoC container using `ApplicationContext`
- Retrieves the Student bean and displays all details

## How It Works

1. Spring scans for classes annotated with `@Component`
2. Creates objects of `Certification` and `Student` in the IoC container
3. When `Student` bean is created, Spring automatically injects the `Certification` bean using `@Autowired`
4. No manual object creation (`new` keyword) is required for the Certification object

## Prerequisites

- JDK 11 or higher
- Maven 3.6 or higher

## Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn exec:java -Dexec.mainClass="com.example.MainApp"
```

## Expected Output

```
=== Spring Autowiring Demo ===

Student Details:
----------------
Student ID: 1
Student Name: John Doe
Student Gender: Male

Certification Details (Injected via @Autowired):
------------------------------------------------
Certification ID: 101
Certification Name: AWS Solutions Architect
Date of Completion: 2024-06-15

=== Complete Student Object ===
Student{id=1, name='John Doe', gender='Male', certification=Certification{id=101, name='AWS Solutions Architect', dateOfCompletion=2024-06-15}}
```

## Concepts Demonstrated

- Spring IoC Container
- Component Scanning
- Autowiring with @Autowired
- Java-based Configuration (@Configuration, @ComponentScan)
- Bean creation and dependency injection

