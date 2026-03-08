package com.training.model;

/**
 * Student class demonstrating Dependency Injection
 * Fields: studentId, name, course, year
 */
public class Student {
    
    private String studentId;
    private String name;
    private String course;
    private int year;
    
    // Default constructor
    public Student() {
    }
    
    // Constructor with studentId and name (for mixed injection)
    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }
    
    // Constructor with all fields (Constructor Injection)
    public Student(String studentId, String name, String course, int year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }
    
    // Getter and Setter methods
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    // Setter for course (Setter Injection)
    public void setCourse(String course) {
        this.course = course;
    }
    
    public String getCourse() {
        return course;
    }
    
    // Setter for year (Setter Injection)
    public void setYear(int year) {
        this.year = year;
    }
    
    public int getYear() {
        return year;
    }
    
    // Display student information
    public void displayInfo() {
        System.out.println("Student Details:");
        System.out.println("-----------------");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Year: " + year);
    }
    
    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name + 
               ", course=" + course + ", year=" + year + "]";
    }
}

