// ---------------------------------
// Symbolic and Numerical Calculator
// ---------------------------------

import java.util.*;

public class HW5_Calculator {
    // Is it operator or operand.
    public static String what(String s) {
        if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")
                || s.equals("^") || s.equals("(") || s.equals(")"))
            return "opt";
        else
            return "op";
    }

    public static boolean hasPrecedence(String s1, String s2) {
        int n1 = 0, n2 = 0;
        switch (s1) {
            case "^" -> n1 = 3;
            case "*", "/" -> n1 = 2;
            case "+", "-" -> n1 = 1;
        }
        switch (s2) {
            case "^" -> n2 = 3;
            case "*", "/" -> n2 = 2;
            case "+", "-" -> n2 = 1;
        }

        if (s2.equals("("))
            return true;

        // Because a second ^ has precedence over the first one.
        return n1 > n2 || s1.equals("^");
    }

    public static double calculate(Double op1, String opt, Double op2) {
        switch (opt) {
            case "^" -> { return Math.pow(op1, op2); }
            case "*" -> { return op1 * op2; }
            case "/" -> { return op1 / op2; }
            case "+" -> { return op1 + op2; }
            case "-" -> { return op1 - op2; }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Symbolic or Numerical? (S/N): ");
        String type = input.nextLine();
        System.out.println("Rules: \n" +
                "1. Split with spaces (1 space each). like: 'x - y * z'.\n" +
                "2. Negative numbers without space. like '-5'.\n" +
                "3. Write '2 * ( 3 + 5 )'. Not '2 ( 3 + 5 )'.\n" +
                "Enter the expression: ");
        String str = input.nextLine();
        String[] s = str.trim().split(" ");
        String[] s0 = str.trim().split(" ");
        // "- (..." ----> "0 - (..."
        if (s0[0].equals("-") && s0[1].equals("(")) {
            s = new String[s0.length + 1];
            s[0] = "0";
            for (int i = 0; i < s0.length; i++)
                s[i + 1] = s0[i];
        }

        // Part 1 - Infix to Postfix
        Stack<String> op = new Stack<>();
        Stack<String> opt = new Stack<>();

        for (String x: s) {
            // x == op
            if (what(x).equals("op"))
                op.push(x);
            // x == (
            else if (x.equals("("))
                opt.push(x);
            // x == )
            else if (x.equals(")")) {
                while (!opt.peek().equals("(")) {
                    String op2 = op.pop(), op1 = op.pop(), optS = opt.pop();
                    op.push(op1 + " " + op2 + " " + optS);
                }
                opt.pop();
            }
            // x == opt
            else {
                // x has not precedence
                while (!opt.isEmpty() && !hasPrecedence(x, opt.peek())) {
                    String op2 = op.pop(), op1 = op.pop(), optS = opt.pop();
                    op.push(op1 + " " + op2 + " " + optS);
                }
                // x has precedence
                opt.push(x);
            }
        }

        while (!opt.isEmpty()) {
            String op2 = op.pop(), op1 = op.pop(), optS = opt.pop();
            op.push(op1 + " " + op2 + " " + optS);
        }

        String PostFix = op.pop();
        System.out.println("The Postfix expression: \n" + PostFix);

        // Part 2 - Infix to Prefix
        op = new Stack<>();
        opt = new Stack<>();

        for (String x: s) {
            // x == op
            if (what(x).equals("op"))
                op.push(x);
            // x == (
            else if (x.equals("("))
                opt.push(x);
            // x == )
            else if (x.equals(")")) {
                while (!opt.peek().equals("(")) {
                    String op2 = op.pop(), op1 = op.pop(), optS = opt.pop();
                    op.push(optS + " " + op1 + " " + op2);
                }
                opt.pop();
            }
            // x == opt
            else {
                // x has not precedence
                while (!opt.isEmpty() && !hasPrecedence(x, opt.peek())) {
                    String op2 = op.pop(), op1 = op.pop(), optS = opt.pop();
                    op.push(optS + " " + op1 + " " + op2);
                }
                // x has precedence
                opt.push(x);
            }
        }

        while (!opt.isEmpty()) {
            String op2 = op.pop(), op1 = op.pop(), optS = opt.pop();
            op.push(optS + " " + op1 + " " + op2);
        }

        String PreFix = op.pop();
        System.out.println("The Prefix expression: \n" + PreFix);


        if (type.equals("S") || type.equals("s"))
            return;

        // Part 3 - Now, the if Statement passed, so the expression is Numerical and should be calculated.
        s = PostFix.split(" ");
        Stack<Double> St = new Stack<>();

        for (String x: s) {
            if (what(x).equals("op")) {
                try {
                    St.push(Double.parseDouble(x));
                }
                catch (Exception e) {
                    return;
                }
            }
            else {
                double op2 = St.pop(), op1 = St.pop();
                St.push(calculate(op1, x, op2));
            }
        }

        System.out.println("The result: " + St.pop());
    }
}
