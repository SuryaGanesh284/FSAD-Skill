# Spring Dependency Injection - Constructor & Setter Injection

## Overview
This project demonstrates Spring Dependency Injection (DI) using both XML and Annotation configurations. It shows how to inject values into objects without manually assigning them, using Constructor Injection and Setter Injection.

## Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

## Project Structure
```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── training/
│   │           ├── MainApp.java                    # Combined main class
│   │           ├── model/
│   │           │   └── Student.java                # POJO class
│   │           ├── xml/
│   │           │   └── MainAppXML.java             # XML config main class
│   │           └── annotation/
│   │               ├── AppConfig.java              # Annotation config
│   │               └── MainAppAnnotation.java      # Annotation main class
│   └── resources/
│       └── applicationContext.xml                   # XML configuration
└── test/
```

## Features Implemented

### 1. Student Class
- **Fields**: studentId, name, course, year
- **Constructors**:
  - Default constructor
  - Constructor with studentId and name
  - Constructor with all fields (Constructor Injection)
- **Setter Methods**: For all fields (Setter Injection)

### 2. XML Configuration
- **Constructor Injection**: Using `<constructor-arg>` tags
- **Setter Injection**: Using `<property>` tags
- **Mixed Injection**: Combination of both

### 3. Annotation Configuration
- **@Configuration**: Java-based configuration class
- **@Bean**: Bean definition method

## How to Run

### Using Maven
```bash
# Compile the project
mvn clean compile

# Run the main application
mvn exec:java -Dexec.mainClass="com.training.MainApp"

# Run XML configuration demo
mvn exec:java -Dexec.mainClass="com.training.xml.MainAppXML"

# Run Annotation configuration demo
mvn exec:java -Dexec.mainClass="com.training.annotation.MainAppAnnotation"
```

### Using IDE
1. Import the project as a Maven project
2. Run `MainApp.java` to see all demos
3. Or run individual main classes for specific demos

## Sample Output
```
╔════════════════════════════════════════════════════════════╗
║   Spring Dependency Injection - Constructor & Setter      ║
╚════════════════════════════════════════════════════════════╝

┌────────────────────────────────────────────────────────────┐
│              XML Configuration Demo                        │
└────────────────────────────────────────────────────────────┘

✓ Spring XML Container loaded successfully!

▶ Constructor Injection (XML):
  Student [studentId=STU001, name=John Doe, course=Computer Science, year=3]

▶ Setter Injection (XML):
  Student [studentId=STU002, name=Jane Smith, course=Information Technology, year=2]

▶ Mixed Injection (XML):
  Student [studentId=STU003, name=Bob Johnson, course=Electrical Engineering, year=4]

┌────────────────────────────────────────────────────────────┐
│           Annotation Configuration Demo                    │
└────────────────────────────────────────────────────────────┘

✓ Spring Annotation Container loaded successfully!

▶ Constructor Injection (Annotation):
  Student [studentId=STU101, name=Alice Brown, course=Data Science, year=1]

▶ Setter Injection (Annotation):
  Student [studentId=STU102, name=Charlie Wilson, course=Machine Learning, year=2]

▶ Mixed Injection (Annotation):
  Student [studentId=STU103, name=Diana Lee, course=Artificial Intelligence, year=3]
```

## Dependency Injection Types

### Constructor Injection
- Dependencies are injected through the constructor
- Good for mandatory dependencies
- Ensures object is fully initialized when created

### Setter Injection
- Dependencies are injected through setter methods
- Good for optional dependencies
- Allows for partial configuration and reassignment

## Technologies Used
- Spring Framework 6.1.0
- Java 11
- Maven

## Author
Training Institute

