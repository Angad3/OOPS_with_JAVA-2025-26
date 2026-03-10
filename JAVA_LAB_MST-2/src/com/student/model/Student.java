package com.student.model;

public class Student {

    private String studentId;
    private String Name;
    private double marks;

    public Student(String studentId, String Name){
        this.studentId = studentId;
        this.Name = Name;
    }

    public void AddMarks(int marks){
        this.marks = marks;
    }

    public double getMarks(){
        return marks;
    }

    public String toString(){
        return studentId + " " + Name + " " + marks;
    }
}