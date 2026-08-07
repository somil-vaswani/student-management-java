package com.studentmanagement.core;

public class Student 
{
    private int studentId;
    private String firstname;
    private String lastname;
    private String email;
    private long number ;


    // Constructor
    public Student(int studentId, String firstname,String lastname, String email, long number) 
    {
        this.studentId = studentId;
        this.firstname = firstname;
        this.email = email;
        this.number = number;
        this.lastname=lastname;
    }

    // Getters 
    public String getfirstname() 
    {
        return firstname;
    }

    public String getlastname() 
    {
        return lastname;
    }

    public String getemail() 
    {
        return email;
    }

    public long getnumber() 
    {
        return number;
    }

    public int getStudentId() 
    {
        return studentId;
    }
}