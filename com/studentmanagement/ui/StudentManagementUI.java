//java project involving concept of oops(inheritance,encapsulation,polymorphism,interface)on topic students management involving details of students,subjects and their grades

package com.studentmanagement.ui;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.studentmanagement.core.Grade;
import com.studentmanagement.core.Student;
import com.studentmanagement.core.StudentManagementSystem;
import com.studentmanagement.core.Subject;

public class StudentManagementUI extends StudentManagementSystem {
    private static int count(long num) {
        int x = 0;
        while (num > 0) {
            num = num / 10;
            x++;
        }
        return x;
    }

private static char Grading(int marks) {
        if (marks > 90&& marks<=100) {
            return 'A';
        } else if (marks <= 90 && marks > 80) {
            return 'B';
        } else if (marks <= 80 && marks > 70) {
            return 'C';
        } else if (marks <= 70 && marks > 60) {
            return 'D';
        } else if (marks <= 60 && marks > 40) {
            return 'E';
        }
        return 'F';
    }

public static boolean proper(String str) {
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int choice;
        try {
            do {
                System.out.println(
                        "\npress 1 to add student\npress 2 to remove student\npress 3 to view student deatails\npress 4 to modify student details\npress 5 to add subject\npress 6 to remove subject\npress 7 to view subject deatails\npress 8 to modify subject details\npress 9 to add grades\npress 10 to view grade\npress 11 to modify grade details\npress 12 to exit");
                choice = sc.nextInt();
                switch (choice) {
                    case 1: {
                        System.out.print("enter student ID : ");
                        int SID = sc.nextInt();
                        try {
                            if (searchStudent(SID).getStudentId() == SID) {
                                System.out.println("student alredy present");
                            }
                        } catch (NullPointerException e) {
                            System.out.print("enter student first name : ");
                            String SFIRSTNAME = sc.next();
                            System.out.print("enter student last name : ");
                            String SLASTNAME = sc.next();
                            if (proper(SLASTNAME + SFIRSTNAME) == false) {
                                System.out.println("Invalid student name");
                                break;
                            }
                            System.out.print("enter student email : ");
                            String SGMAIL = sc.next();
                            if (SGMAIL.indexOf("@gmail.com") == -1) {
                                System.out.println("invalid gmail ID");
                                break;
                            }
                            System.out.print("enter student phone number : ");
                            long SNUMBER = sc.nextLong();
                            if (count(SNUMBER) != 10 && SNUMBER < 0) {
                                System.out.println("invalid number");
                                break;
                            }
                            Student ob = new Student(SID, SFIRSTNAME, SLASTNAME, SGMAIL, SNUMBER);
                            addStudent(ob);
                        }
                        break;
                    }
                    case 2: {
                        System.out.println("enter student ID");
                        int SID = sc.nextInt();
                        try {
                            if (searchStudent(SID).getStudentId() == SID) {
                                removeStudent(SID);
                            }
                        } catch (NullPointerException e) {
                            System.out.println("no such student");
                        }

                        break;
                    }
                    case 3: {
                        System.out.println("enter student ID");
                        int SID = sc.nextInt();
                        try {
                            String name = searchStudent(SID).getfirstname().substring(0, 1).toUpperCase()
                                    + searchStudent(SID).getfirstname().substring(1) + " "
                                    + searchStudent(SID).getlastname().substring(0, 1).toUpperCase()
                                    + searchStudent(SID).getlastname().substring(1);
                            System.out.println("student name : " + name + "\nstudent gmail : "
                                    + searchStudent(SID).getemail() + "\nstudent number : "
                                    + searchStudent(SID).getnumber());
                        } catch (NullPointerException e) {
                            System.out.println("no such student");
                        }
                        break;
                    }
                    case 4: {
                        System.out.println("enter student ID");
                        int SID = sc.nextInt();
                        try {
                            if (searchStudent(SID).getStudentId() == SID) {
                                System.out.println(
                                        "press 1 if you want to change name\npress 2 of you want to change email\npress 3 if you want to change phone number");
                                int op = sc.nextInt();
                                switch (op) {
                                    case 1: {
                                        System.out.print("enter new name : ");
                                        String sfirstname = sc.next();
                                        String slastname = sc.next();
                                        if (proper(slastname + sfirstname) == false) {
                                            System.out.println("Invalid student name");
                                            break;
                                        }
                                        String semail = searchStudent(SID).getemail();
                                        long snumber = searchStudent(SID).getnumber();
                                        removeStudent(SID);
                                        Student y = new Student(SID, sfirstname, slastname, semail, snumber);
                                        addStudent(y);
                                        break;
                                    }
                                    case 2: {
                                        System.out.print("enter new email : ");
                                        String sfirstname = searchStudent(SID).getfirstname();
                                        String slastname = searchStudent(SID).getlastname();
                                        String semail = sc.next();
                                        if (semail.indexOf("@gmail.com") == -1) {
                                            System.out.println("invalid gmail ID");
                                            break;
                                        }
                                        long snumber = searchStudent(SID).getnumber();
                                        removeStudent(SID);
                                        Student y = new Student(SID, sfirstname, slastname, semail, snumber);
                                        addStudent(y);
                                        break;
                                    }
                                    case 3: {
                                        System.out.print("enter new phone number : ");
                                        String sfirstname = searchStudent(SID).getfirstname();
                                        String slastname = searchStudent(SID).getlastname();
                                        String semail = searchStudent(SID).getemail();
                                        long snumber = sc.nextLong();
                                        if (count(snumber) != 10 && snumber < 0) {
                                            System.out.println("invalid number");
                                            break;
                                        }
                                        removeStudent(SID);
                                        Student y = new Student(SID, sfirstname, slastname, semail, snumber);
                                        addStudent(y);
                                        break;
                                    }
                                    default: {
                                        System.out.println("invalid choice");
                                    }
                                }
                            }
                        } catch (NullPointerException e) {
                            System.out.println("no such student");
                        }
                        break;
                    }
                    case 5: {
                        System.out.print("enter subject ID : ");
                        int CID = sc.nextInt();
                        try {
                            if (searchSubject(CID).getSubjectId() == CID) {
                                System.out.println("subject alredy present");
                            }
                        } catch (NullPointerException e) {
                            System.out.print("enter subject name : ");
                            String CNAME = sc.next();
                            if (proper(CNAME) == false) {
                                System.out.println("Invalid subject name");
                                break;
                            }
                            System.out.print("enter subject total marks/credits : ");
                            int CMARKS = sc.nextInt();
                            Subject c = new Subject(CID, CNAME, CMARKS);
                            addSubject(c);
                        }
                        break;
                    }
                    case 6: {
                        System.out.println("enter subject ID");
                        int CID = sc.nextInt();
                        try {
                            if (searchSubject(CID).getSubjectId() == CID) {
                                removeSubject(CID);
                            }
                        } catch (NullPointerException e) {
                            System.out.println("no such subject");
                        }
                        break;
                    }
                    case 7: {
                        System.out.println("enter subject ID");
                        int CID = sc.nextInt();
                        try {
                            System.out.println("subject name : " + searchSubject(CID).getSubjectName()
                                    + "\nsubject credits : " + searchSubject(CID).getcredits());
                        } catch (NullPointerException e) {
                            System.out.println("no such student");
                        }
                        break;
                    }
                    case 8: {
                        System.out.println("enter subject ID");
                        int CID = sc.nextInt();
                        try {
                            if (searchSubject(CID).getSubjectId() == CID) {
                                System.out.println(
                                        "press 1 if you want to change name\npress 2 of you want to change credits");
                                int op = sc.nextInt();
                                switch (op) {
                                    case 1: {
                                        System.out.print("enter new name : ");
                                        String cname = sc.next();
                                        if (proper(cname) == false) {
                                            System.out.println("Invalid subject name");
                                            break;
                                        }
                                        int cmark = searchSubject(CID).getcredits();
                                        removeSubject(CID);
                                        Subject c = new Subject(CID, cname, cmark);
                                        addSubject(c);
                                        break;
                                    }
                                    case 2: {
                                        System.out.print("enter new credits : ");
                                        String cname = searchSubject(CID).getSubjectName();
                                        int cmark = sc.nextInt();
                                        removeSubject(CID);
                                        Subject c = new Subject(CID, cname, cmark);
                                        addSubject(c);
                                        break;
                                    }
                                    default: {
                                        System.out.println("invalid choice");
                                    }
                                }
                            }
                        } catch (NullPointerException e) {
                            System.out.println("no such subject");
                        }
                        break;
                    }
                    case 9: {
                        System.out.print("enter student ID : ");
                        int SID = sc.nextInt();
                        System.out.print("enter subject ID : ");
                        int CID = sc.nextInt();
                        try {
                            if (searchSubject(CID).getSubjectId() == CID && searchStudent(SID).getStudentId() == SID) {
                                try {
                                    if (searchGrades(SID, CID).getsubjectId() == CID) {
                                        System.out.println("grade is alredy present");
                                    }
                                } catch (NullPointerException e1) {
                                    System.out.print("enter marks in MSt 1 : ");
                                    int a = sc.nextInt();
                                    System.out.print("enter marks in MSt 2 : ");
                                    int b = sc.nextInt();
                                    System.out.print("enter marks by assignment and attendance : ");
                                    int c = sc.nextInt();
                                    System.out.print("enter marks in end sem : ");
                                    int d = sc.nextInt();
                                    if ((a<0||a>10)||(b<0||b>10)||(c<0||c>10)||(d<0||d>70)) {
                                        System.out.println("Invalid marks");
                                        break;
                                    }
                                    char ga = Grading(a + b + c + d);
                                    Grade gr = new Grade(SID, CID, ga);
                                    addGrade(gr);
                                }
                            }
                        } catch (NullPointerException e) {
                            System.out.println("subject or student may not be there");
                        }
                        break;
                    }
                    case 10: {
                        System.out.print("enter student ID : ");
                        int SID = sc.nextInt();
                        try {
                            if (searchStudent(SID).getStudentId() == SID) {
                                try {
                                    searchGrades(SID);
                                } catch (NullPointerException e1) {
                                    System.out.print("no such grade ");
                                }
                            }
                        } catch (NullPointerException e) {
                            System.out.println("student may not be there");
                        }
                        break;
                    }
                    case 11: {
                        System.out.print("enter student ID : ");
                        int SID = sc.nextInt();
                        System.out.print("enter subject ID : ");
                        int CID = sc.nextInt();
                        try {
                            if (searchSubject(CID).getSubjectId() == CID && searchStudent(SID).getStudentId() == SID) {
                                try {
                                    if (searchGrades(SID, CID).getsubjectId() == CID) {
                                        System.out.print("enter new marks in MSt 1 : ");
                                        int a = sc.nextInt();
                                        System.out.print("enter new marks in MSt 2 : ");
                                        int b = sc.nextInt();
                                        System.out.print("enter new marks by assignment and attendance : ");
                                        int c = sc.nextInt();
                                        System.out.print("enter new marks in end sem : ");
                                        int d = sc.nextInt();
                                        if ((a<0||a>10)||(b<0||b>10)||(c<0||c>10)||(d<0||d>70)) {
                                            System.out.println("Invalid marks");
                                            break;
                                        }
                                        char ga = Grading(a + b + c + d);
                                        removeGrade(CID, SID);
                                        Grade gr = new Grade(SID, CID, ga);
                                        addGrade(gr);
                                    }
                                } catch (NullPointerException e1) {
                                    System.out.print("no such grade ");
                                }
                            }
                        } catch (NullPointerException e) {
                            System.out.println("subject or student may not be");
                        }
                        break;
                    }
                    case 12: {
                        break;
                    }
                    default: {
                        System.out.println("invalid choice");
                    }
                }
            } while (choice != 12);
        } catch (InputMismatchException e) {
            System.out.println("Input mismatched");
        }
        sc.close();
        System.out.println("Thank You !");
    }
}