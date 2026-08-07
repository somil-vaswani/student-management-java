import java.util.Stack;

public class InfixInStack {

    static int CheckOperatorPriority(Character ch) {
        if (ch == '+' || ch == '-') {
            return 1;
        }
        return 2;
    }

    static int ValueOfChar(Character ch, int val1, int val2) {
        if (ch == '+') {
            return val1 + val2;
        } else if (ch == '-') {
            return val1 - val2;
        } else if (ch == '*') {
            return val1 * val2;
        }
        return val1 / val2;
    }

    static String InfixToPostfix(String str) {
        Stack<String> val = new Stack<>();
        Stack<Character> ope = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                String s = "" + str.charAt(i);
                val.push(s);
            } else if (ope.size() == 0 || str.charAt(i) == '(' || ope.peek() == '(') {
                ope.push(str.charAt(i));
            } else if (str.charAt(i) == ')') {
                while (ope.peek() != '(') {
                    String val1 = val.pop();
                    String val2 = val.pop();
                    String s = val2 + val1 + ope.pop();
                    val.push(s);
                }
                ope.pop();
            } else {
                if (CheckOperatorPriority(str.charAt(i)) <= CheckOperatorPriority(ope.peek())) {
                    String val1 = val.pop();
                    String val2 = val.pop();
                    String s = val2 + val1 + ope.pop();
                    val.push(s);
                }
                ope.push(str.charAt(i));
            }
        }
        while (val.size() != 1) {
            String val1 = val.pop();
            String val2 = val.pop();
            String s = val2 + val1 + ope.pop();
            val.push(s);
        }
        return val.peek();
    }

    static int PostfixAns(String str) {
        Stack<Integer> val = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                val.push(str.charAt(i) - 48);
            } else {
                int val1 = val.pop();
                int val2 = val.pop();
                val.push(ValueOfChar(str.charAt(i), val2, val1));
            }
        }
        return val.peek();
    }

    static String PostfixToInfix(String str) {
        Stack<String> val = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 'a' && str.charAt(i) <= 'z') {
                String s = "" + str.charAt(i);
                val.push(s);
            } 
            else {
                String val1 = val.pop();
                String val2 = val.pop();
                String s = "("+val2 +str.charAt(i)+ val1+")" ;
                val.push(s);
            }
        }
        return val.peek();
    }


    static int InfixAns(String str) {
        Stack<Integer> val = new Stack<>();
        Stack<Character> ope = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                val.push(str.charAt(i) - 48);
            } else if (ope.size() == 0 || str.charAt(i) == '(' || ope.peek() == '(') {
                ope.push(str.charAt(i));
            } else if (str.charAt(i) == ')') {
                while (ope.peek() != '(') {
                    int val1 = val.pop();
                    int val2 = val.pop();
                    val.push(ValueOfChar(ope.pop(), val2, val1));
                }
                ope.pop();
            } else {
                if (CheckOperatorPriority(str.charAt(i)) <= CheckOperatorPriority(ope.peek())) {/// stack pe hai* and aaya +
                    int val1 = val.pop();
                    int val2 = val.pop();
                    val.push(ValueOfChar(ope.pop(), val2, val1));
                }
                ope.push(str.charAt(i));
            }
        }
        while (val.size() != 1) {
            int val1 = val.pop();
            int val2 = val.pop();
            val.push(ValueOfChar(ope.pop(), val2, val1));
        }
        return val.pop();
    }

    public static void main(String[] args) {
        String str = "A*(B*(C/(A+B)-C))";
        System.out.println(InfixToPostfix(str));
    }

}
