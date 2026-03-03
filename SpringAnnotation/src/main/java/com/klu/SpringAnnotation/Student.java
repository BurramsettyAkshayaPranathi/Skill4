package com.klu.SpringAnnotation;

import org.springframework.stereotype.Component;

@Component   // Marks this as a Spring Bean
public class Student {

    private int studentId;
    private String name;
    private String course;
    private int year;

    // Constructor (All fields)
    public Student() {
        this.studentId = 101;
        this.name = "Akshaya";
        this.course = "Spring Framework";
        this.year = 2026;
    }

    // Setter methods (at least two)
    public void setCourse(String course) {
        this.course = course;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Course     : " + course);
        System.out.println("Year       : " + year);
    }
}