package com.studentmanagement.core;

public class Grade  
{
    private int studentId;
    private int subjectId;
    private char grade;

    // Constructor
    public Grade(int studentId, int subjectId, char grade) 
    {
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.grade = grade;
    }

    // Getters 
    public int getstudentId() 
    {
        return studentId;
    }

    public int getsubjectId() 
    {
        return subjectId;
    }

    public char getgrade() 
    {
        return grade;
    }
}

