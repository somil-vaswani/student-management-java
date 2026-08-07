import java.util.*;
class game {
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int com=0,you=0;
        while(you<3 && com<3)
        {
            System.out.println("\n\n0 for rock or\n1 for paper or\n2 for scissor\nenter your choice:-");
            int user=sc.nextInt();
            Random ran=new Random();
            int random=ran.nextInt(3);
            if(user>2||user<0) 
            {
                System.out.println("invalid choice"); 
                continue;
            }
            else if(random==user) 
            {
            System.out.print("draw");
            }
            else if(random==user+1||user-random==2) 
            {
                com++;
                System.out.print("computer wins");
            }
            else   
            {
                you++; 
                System.out.print("you wins");
            }
            System.out.print(" as computer chooses ");   
            switch (random) 
            {
                case 0 -> System.out.print("rock");
                case 1 -> System.out.print("paper");
                case 2 -> System.out.print("scissor");
            }
            System.out.print(" and you chooses ");   
            switch (user) 
            {
                case 0 -> System.out.print("rock");
                case 1 -> System.out.print("paper");
                case 2 -> System.out.print("scissor"); 
            }
            System.out.println("\n\nyour score : "+you+"\ncomputer score : "+com);
        }
        sc.close();
        if(you>com)
        { 
        System.out.println("\nyou are winner");
        }
        else
        { 
        System.out.println("\ncomputer is winner");
        }
    }
}