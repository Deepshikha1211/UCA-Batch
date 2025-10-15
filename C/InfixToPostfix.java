import java.util.*;

public class InfixToPostfix {
    // precedence: * / > + -
    private static int precedence(char op) {
        if (op == '*' || op == '/') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    public static void main(String[] args) {
        String infix = "(3+2)*5"; 
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);

            // Operand
            if (Character.isDigit(ch)) {
                postfix.append(ch);
            }
            // Left parenthesis
            else if (ch == '(') {
                stack.push(ch);
            }
            // Right parenthesis
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                stack.pop(); // remove '('
            }
            // Operator
            else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(ch)) {
                    postfix.append(stack.pop());
                }
                stack.push(ch);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        System.out.println("Infix Expression: " + infix);
        System.out.println("Postfix Expression: " + postfix.toString());
    }
}
