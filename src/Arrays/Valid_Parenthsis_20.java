package Arrays;

import java.util.Stack;

public class Valid_Parenthsis_20 {

    public static boolean solution1(String s){
        

        Stack<Character> st = new Stack<>();

        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }else if(!st.isEmpty() && ch == ')' && st.peek() == '('){
                st.pop();
            }else if(!st.isEmpty() && ch == '}' && st.peek() == '{'){
                st.pop();
            }else if(!st.isEmpty() && ch == ']' && st.peek() == '['){
                st.pop();
            }else {
                return false;
            }
        }

        return st.isEmpty();
    }
    
    public static void main(String[] args) {
        String s = "(()){}[]";

        System.out.println(solution1(s));
    }
}
