package com.student.util;

public class InvalidMarksException extends Exception{
    public InvalidMarksException(){
        super("marks should be strictly from 0 to 100");
    }
}