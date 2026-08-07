import java.util.*;
class Prime {
    static int isprime(int n){
        for (int i = 2; i*i <= n; i++) {
            if(n%i==0){
                return 0;
            }   
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println(71&16);
        int n=sc.nextInt();
        int m=sc.nextInt();
        sc.close();
        for(int i=n;i<=m-2;i++){
            if(isprime(i)==1 && isprime(i+2)==1 && i%2!=0&&i!=1){
                System.out.print("("+i+","+(i+2)+") ");
            }
        }
    }
}
