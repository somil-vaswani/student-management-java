public class TowerOfHanoi {
    public static void move(int number, char src, char dest, char extra) {
      if(number==0){
            return;
        }
        move(number-1,src,extra,dest);
        System.out.println("move disk "+number+" from "+src+" to "+dest);
        move(number-1, extra, dest, src);
    }
    public static void main(String[] args) {
       move(8,'A','C','B'); 
    }
}
