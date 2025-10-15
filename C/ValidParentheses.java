import java.util.Stack;

public class ValidParentheses {

 public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                st.push(ch);
            }else{
                if(st.isEmpty()){
                    return false;
                }

                char top=st.pop();
                if(!((ch==')' && top=='(') || (ch=='}' && top=='{') || (ch==']' && top=='['))){
                    return false;
                }
            }
        }

        return st.isEmpty();
        
    }

 public static void main(String[] args) {
        ValidParentheses vp = new ValidParentheses();

        String test1 = "()[]{}";
        String test2 = "([{}])";
        String test3 = "(]";
        String test4 = "([)]";
        String test5 = "{[()]}";

        System.out.println(test1 + " → " + vp.isValid(test1)); // true
        System.out.println(test2 + " → " + vp.isValid(test2)); // true
        System.out.println(test3 + " → " + vp.isValid(test3)); // false
        System.out.println(test4 + " → " + vp.isValid(test4)); // false
        System.out.println(test5 + " → " + vp.isValid(test5)); // true
    }
}
