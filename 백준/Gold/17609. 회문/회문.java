import java.io.*;
import java.util.*;



public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < T; i++) {
            String str = br.readLine();
            int left = 0;
            int right = str.length() - 1;
            int count = 0;
            while (left < right) {

                if (str.charAt(left) == str.charAt(right)) {
                    left ++;
                    right --;
                }
                else {
                    if (isPalindrome(left+1, right, str) || isPalindrome(left, right-1, str)) {
                        count = 1;
                    }
                    else {
                        count = 2;
                    }
                    break;
                }
            }
            sb.append(count).append("\n");
        }
        System.out.println(sb);
    }
    public static boolean isPalindrome(int left, int right, String str) {
        while(left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left ++;
            right --;
        }
        return true;
    }
}