package com.student.service;

import com.student.model.Student;
import com.student.util.InvalidMarksException;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentService{

    public void addStudent(Student s) throws IOException, InvalidMarksException {

        if(s.getMarks() < 0 || s.getMarks() > 100){
            throw new InvalidMarksException();
        }

        FileWriter fw = new FileWriter("students.txt", true);
        fw.write(s.toString() + "\n");
        fw.close();
    }

    public void displayStudents() throws IOException {

        File file = new File("students.txt");
        Scanner scanner = new Scanner(file);

        System.out.println("reading file......................");

        while(scanner.hasNextLine()){
            System.out.println(scanner.nextLine());
        }

        scanner.close();
    }
}