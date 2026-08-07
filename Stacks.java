import java.util.*;

public class Stacks {

    static int[] Nextmax(int[] arr) {
        int n = arr.length;
        int ans[] = new int[n];
        ans[n - 1] = -1;
        Stack<Integer> st = new Stack<>();
        st.push(arr[n - 1]);
        for (int index = n - 2; index >= 0; index--) {
            while (st.size() > 0 && st.peek() < arr[index]) {
                st.pop();
            }
            ans[index] = st.size() == 0 ? -1 : st.peek();
            st.push(arr[index]);
        }
        return ans;
    }

    static int[] Prevmax(int[] arr) {
        int n = arr.length;
        int ans[] = new int[n];
        ans[0] = -1;
        Stack<Integer> st = new Stack<>();
        st.push(arr[0]);
        for (int index = 1; index < n; index++) {
            while (st.size() > 0 && st.peek() < arr[index]) {
                st.pop();
            }
            ans[index] = st.size() == 0 ? -1 : st.peek();
            st.push(arr[index]);
        }
        return ans;
    }

     public String makeGood(String s) {
        Stack<Character> st = new Stack<>();
        Stack<Character> help = new Stack<>();
        st.push(s.charAt(0));
        for (int i = 1; i <s.length(); i++) {
            if(s.charAt(i)-st.peek()=='a'-'A'||s.charAt(i)-st.peek()==-'a'+'A'){
                st.pop();
            }
            else st.push(s.charAt(i));
        }
        String str="";
        while(st.size()!=0){
            help.push(st.pop());
        }
        while(help.size()!=0){
            str+=help.pop();
        }
       return str;
    }

    public static void RecPushBottom(Stack<Integer> st, int number, int index) {
        if (st.size() == index) {
            st.push(number);
            return;
        }
        int c = st.pop();
        RecPushBottom(st, number, index);
        st.push(c);
    }

    public static void RecDelBottom(Stack<Integer> st, int index) {
        if (st.size() == 1 + index) {
            st.pop();
            return;
        }
        int c = st.pop();
        RecDelBottom(st, index);
        st.push(c);
    }

    static int MinMakeBal(Stack<Character> st, String str) {
        int ctr = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(' || str.charAt(i) == '{') {
                st.push(str.charAt(i));
            } else {
                if (st.size() == 0) {// ({}})
                    ctr++;
                } else {
                    if ((st.peek() == '{' && str.charAt(i) == '}') || (st.peek() == '(' && str.charAt(i) == ')')) {
                        st.pop();
                    } else
                        ctr++;
                }
            }
        }
        return ctr + st.size();
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(2);
        st.push(12);
        st.push(52);
        st.push(29);

        // System.out.println(st);
        // Stack<Character> srt = new Stack<>();
        // String str="({}}({)";
        // System.out.println(MinMakeBal(srt, str));
        int res[] = Prevmax(new int[] { 1, 3, 2, 1, 8, 6, 3, 4 });
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }

    }
}