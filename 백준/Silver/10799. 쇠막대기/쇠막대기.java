import java.io.*;
import java.util.*;



public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        Stack<Character> stack = new Stack<>();
        int result = 0;
        int size = 0;

        String str = br.readLine();

        boolean flag = false;
        for (int i=0; i<str.length(); i++) {
            char s = str.charAt(i);

            if (s == '(') {
                // 다음이 )이다 -> 레이저이니 size 추가 x
                if (i+1<str.length() && str.charAt(i+1) == ')') {
                    flag = true;
                }
                else {
                    size ++;
                    result++;
                }
                stack.push(s);
            }
            else {
                // 레이저일때
                if (flag) {
                    result += size;
                    flag = false;
                }
                else {
                    size--;
                }
                stack.pop();
            }
        }
        System.out.println(result);


    }


}