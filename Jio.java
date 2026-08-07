import java.util.Scanner;

interface Company {
    public abstract void enteries();
    public abstract void display();
    public abstract void add();
}

abstract class T1 implements Company {
    Scanner sc = new Scanner(System.in);
    String name;
    long number;

    public void enteries() {
        System.out.print("Enter name : ");
        name = sc.next();
        System.out.print("Enter number : ");
        number = sc.nextLong();
    }
}

abstract class T2 extends T1 {
    public void display() {
        super.enteries();
        System.out.println("1 : add balance of 50 call hours for Rs.20 \n2 : add balance of 100 call hours for Rs.35");
    }
}

class T3 extends T2 {
    int balance = 0;
    public void add() {
        super.display();
        System.out.print("enter your choice : ");
        int choice = sc.nextInt();
        if (choice == 1) {
            balance += 50;
        } else if (choice == 2) {
            balance += 100;
        } else
            System.out.println("invalid choice");
    }
}

public class Jio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        T3 ob = new T3();
        System.out.println("1 : scan enteries of customer \n2 : display plans\n3 : plan activation");
        int c = sc.nextInt();
        switch (c) {
            case 1:
                ob.enteries();
                break;
            case 2:
                ob.display();
                break;
            case 3:
                ob.add();
                break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}
