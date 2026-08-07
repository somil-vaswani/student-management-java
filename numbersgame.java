import java.util.*;

public class numbersgame {
    static void prime(int n) {
        boolean prme = true;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {

                prme = false;
                break;
            }
        }
        if (!prme && n % 2 == 0)
            System.out.println("Hint:- It is composite even number");
        else if (!prme && n % 2 == 1)
            System.out.println("Hint:- It is composite odd number");
        else
            System.out.println("Hint:- It is prime number");

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();
        int random;
        do {
            random = ran.nextInt(101);// number shouldn't be 0 or 1
        } while (random == 0 || random == 1);

        System.out.println("choose a number between 2 to 100");
        int user = sc.nextInt();
        for (int i = 0; i < 3; i++) {
            if (random > user) {
                System.out.println("you choose a number smaller then computer");
            } else if (user == random) {
                System.out.printf("you win");
                sc.close();
                return;
            } else {
                System.out.println("you choose a number greater then computer");
            }
            if (i == 2)
                prime(random);
            user = sc.nextInt();

        }
        sc.close();

        System.out.printf("you loose as computer chooses %d", random);

    }
}