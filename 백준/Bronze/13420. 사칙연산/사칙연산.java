
import org.w3c.dom.Node;

import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        int N = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();


        for (int i = 0; i < N; i++) {
            String[] input = br.readLine().split(" ");

            long num1 = Long.parseLong(input[0]);
            long num2 = Long.parseLong(input[2]);
            String operator = input[1];

            long result = Long.parseLong(input[4]);

            long answer = 0;

            if (operator.equals("+")) {
                answer = num1 + num2;
            }
            else if (operator.equals("-")) {
                answer = num1 - num2;
            }
            else if (operator.equals("*")) {
                answer = num1 * num2;
            }
            else {
                answer = num1 / num2;
            }
            if (answer == result) {
                sb.append("correct\n");
            }
            else {
                sb.append("wrong answer\n");
            }
        }
        System.out.println(sb);

    }

}