import java.util.Random;

public class StringGen {
    public static void main(String[] args) {
        Random ran = new Random();
        int n = ran.nextInt(51);
        String st="";
        for (int i = 0; i < 4 * n; i++) {
            int k = ran.nextInt(4);
            if(k==0) st+='G';
            else if(k==1) st+='A';
            else if(k==2) st+='C';
            else  st+='T';
        }
        System.out.println(st);
    }
}
