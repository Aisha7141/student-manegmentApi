package com.data2410.studentmanegmentapi;

import jakarta.persistence.*;

/*
  Assignment 3 Task1
 -  Controller handles student related API requests
 - calculate-grades based on marks
 - student entities are updated and results are stored back in the database


 */


@Entity // this is marked as a database entity

public class Student {
    @Id //primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id are generated automatically
    private Long id;

    private String name; // name of the student
    private String course;// which course the student is enrolled in
    private int marks; // marks that the student gets
    private String grade; // grade calculated based on the mark the student achieved

    public Student(){ // default constructor

    }

    // constructor used when creating new student objects
    public Student(String name, String course, int marks) {
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Getter for student ID
    public Long getId() {
        return id;
    }

    //Setter for student ID

    public void setId(Long id) {
        this.id = id;
    }

    //  Getter for student name
    public String getName() {
        return name;
    }

    // Setter for student Name
    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    //Getter for calculated grade
    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
