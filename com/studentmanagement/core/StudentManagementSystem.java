package com.studentmanagement.core;

import java.util.*;
import java.util.List;
import java.io.*;

public abstract class StudentManagementSystem implements Interface {

    private final static List<Student> students = new ArrayList<>();
    private final static List<Subject> subjects = new ArrayList<>();
    private final static List<Grade> grades = new ArrayList<>();

    // Method to save student data in a file
    public static void savestudent() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("student.txt"))) {
            for (Student student : students) {
                writer.write("student id : " + student.getStudentId() + "\n" + "student name : "
                        + student.getfirstname() + " " + student.getlastname() + "\n" + "student email : "
                        + student.getemail() + "\n" + "student number : " + student.getnumber() + "\n");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("error in saving student details : " + e.getMessage());
        }
    }

    // Method to save subject data in a file
    public static void savesubject() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("subject.txt"))) {
            for (Subject subject : subjects) {
                writer.write("subject id : " + subject.getSubjectId() + "\n" + "student name : "
                        + subject.getSubjectName() + "\n" + "student credits : " + subject.getcredits() + "\n");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("error in saving subject details : " + e.getMessage());
        }
    }

    // Method to save grade data in a file
    public static void savegrade() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("grade.txt"))) {
            for (Grade grade : grades) {
                writer.write("student ID : " + grade.getstudentId() + "\n" + "subject ID name : " + grade.getsubjectId()
                        + "\n" + "grade : " + grade.getgrade() + "\n");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("error in saving subject details : " + e.getMessage());
        }
    }

    // Method to add a student
    public final static void addStudent(Student student) {
        //loadStudents();
        if (students.contains(student)==false) {
            students.add(student);
        } 
        savestudent();

    }

    // Method to remove a student
    public final static void removeStudent(int studentId) {
        students.removeIf(student -> student.getStudentId() == studentId);
        savestudent();
    }

    // Method to search for a student by ID
    public final static Student searchStudent(int studentId) {
        //loadStudents();
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }
        return null;
    }

    // Method to add a subject
    public final static void addSubject(Subject subject) {
        subjects.add(subject);
        savesubject();
    }

    // Method to remove a subject
    public final static void removeSubject(int subjectId) {
        subjects.removeIf(subject -> subject.getSubjectId() == subjectId);
        savesubject();
    }

    // Method to search for a subject by ID
    public final static Subject searchSubject(int subjectId) {
        for (Subject subject : subjects) {
            if (subject.getSubjectId() == subjectId) {
                return subject;
            }
        }
        return null;
    }

    // Method to add a grade
    public final static void addGrade(Grade grade) {
        grades.add(grade);
        savegrade();
    }

    // Method to remove a subject
    public final static void removeGrade(int subjectId, int studentId) {
        grades.removeIf(grades -> grades.getsubjectId() == subjectId && grades.getstudentId() == studentId);
        savegrade();
    }

    // Method to search for grades by student ID and subject ID
    public final static Grade searchGrades(int studentId, int subjectID) {
        for (Grade grade : grades) {
            if (grade.getstudentId() == studentId && grade.getsubjectId() == subjectID) {
                return grade;
            }
        }
        return null;
    }

    // Method to search for grades by student ID
    public final static void searchGrades(int studentId) {
        for (Grade grade : grades) {
            if (grade.getstudentId() == studentId) {
                System.out.print("grade : " + grade.getgrade());
                int CID = grade.getsubjectId();
                System.out.println(" in subject : " + searchSubject(CID).getSubjectName());
            }
        }
    }
    public static void main(String[] args) {
        Student student1 = new Student(1, "John", "Doe", "som",934567890);
        System.out.println("Adding student: " + student1.getfirstname() + " " + student1.getlastname());
    }

}