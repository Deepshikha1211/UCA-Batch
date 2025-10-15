import java.util.Stack;

public class LongestValidParentheses {

    // Function to find length of longest valid parentheses substring
    public int findLongestValid(String s) {
        // Counters for '(' and ')'
        int left = 0, right = 0;
        // Stores maximum valid substring length
        int maxLength = 0;

        // ---------- PASS 1: Scan from left to right ----------
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                left++; // count opening bracket
            } else {
                right++; // count closing bracket
            }

            // Balanced substring found
            if (left == right) {
                maxLength = Math.max(maxLength, 2 * right);
            }
            // More closing brackets than opening → reset
            else if (right > left) {
                left = 0;
                right = 0;
            }
        }

        // Reset counters before second pass
        left = 0;
        right = 0;

        // ---------- PASS 2: Scan from right to left ----------
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }

            // Balanced substring found
            if (left == right) {
                maxLength = Math.max(maxLength, 2 * left);
            }
            // More opening brackets than closing → reset
            else if (left > right) {
                left = 0;
                right = 0;
            }
        }

        return maxLength; // final answer
    }

    // Main method for testing
    public static void main(String[] args) {
        LongestValidParentheses solver = new LongestValidParentheses();

        // Hardcoded test cases
        String[] tests = {
            "(()",        // Expected 2
            ")()())",     // Expected 4
            "(()())",     // Expected 6
            "())",        // Expected 2
            "((()))())"   // Expected 8
        };

        // Run each test
        for (String test : tests) {
            int length = solver.findLongestValid(test);
            System.out.println("Input: " + test + " → Longest Valid Length = " + length);
        }
    }
}
