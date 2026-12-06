import java.util.*;
class Solution {
    public int solution(String s) {
        int answer = 0;
        
        for (int i=0; i<s.length(); i++) {
            Stack<String> stack = new Stack<>();
            for (int j=i; j<i+s.length(); j++) {
                int index = j % s.length();
                String st = s.substring(index,index+1);
                if(st.equals("[") || st.equals("{") || st.equals("(")) {
                    stack.push(st);                    
                }
                else {
                    if(st.equals("]") && !stack.isEmpty() && stack.peek().equals("[")) {
                        stack.pop();
                    }
                    else if (st.equals("}") && !stack.isEmpty() && stack.peek().equals("{") ) {
                        stack.pop();
                    }
                    else if (st.equals(")") && !stack.isEmpty() && stack.peek().equals("(")) {
                        stack.pop();
                    }
                    else {
                        stack.push(st);
                    }
                }
            }
            if(stack.isEmpty()) {
                answer++;
            }
        }
        
        return answer;
    }
}