package recursion;
import java.util.*;

public class GenerateParenthesis {
    /**
     * Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
     * 
     * Constraints:
     * 1. 1 <= n <= 8
     * 2. The solution set must not contain duplicate combinations.
     * 
     * Example:
     * Input: n = 3
     * Output: ["((()))","(()())","(())()","()(())","()()()"]
     * 
     * @param n - Number of pairs of parentheses.
     * @returns List<String> - A list of all combinations of well-formed parentheses.
     */
    public List<String> generateParenthesis(int n) {
        if(n == 0) return new ArrayList<>();
        List<String> ans = new ArrayList<>();
        StringBuilder res = new StringBuilder();
        helper(0,0,n,ans,res);
        return ans;
    }

    private void helper(int open, int close, int n, List<String> ans, StringBuilder res) {
       if(res.length() == 2*n){
          ans.add(res.toString());
          return;
       }

       if(open < n){
          res.append('(');
          helper(open+1, close, n, ans, res);
          res.deleteCharAt(res.length() - 1);
       }

       if(close < open){
         res.append(')');
         helper(open, close+1, n, ans, res);
         res.deleteCharAt(res.length() - 1);
       }

    }

    /**
     * Main method for testing the GenerateParenthesis class.
     */
    public static void main(String[] args) {
        GenerateParenthesis gp = new GenerateParenthesis();
        int n = 3;
        List<String> result = gp.generateParenthesis(n);
        List<String> expected = Arrays.asList("((()))", "(()())", "(())()", "()(())", "()()()");
        
        assert result.size() == expected.size() && result.containsAll(expected) : "Test case failed";
    }
}
