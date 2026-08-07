package com.studentmanagement.core;

public class Subject {
    private int subjectId;
    private String subjectName;
    private int credits;

    // Constructor
    public Subject(int subjectId, String subjectName, int credits) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.credits = credits;
    }

    // Getters 
    public int getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getcredits() {
        return credits;
    }
}