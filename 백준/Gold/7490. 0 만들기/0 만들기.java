

import org.w3c.dom.Node;

import java.io.*;
import java.util.*;






public class Main {


    static String[] operator = {" ", "+", "-"};
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for (int i=0; i<T; i++) {
            int N = Integer.parseInt(br.readLine());

            dfs (0, N, new ArrayList<>());

            if (i <T-1) {
                sb.append("\n");
            }
        }
        System.out.println(sb);




    }
    public static void dfs(int depth, int N, List<String> list) {
        if (depth == N-1) {
            int num = calculate(list);
            if (num == 0) {
                sb.append(1);

                for (int i=0; i<list.size(); i++) {
                    sb.append(list.get(i)).append(i+2);
                }
                sb.append("\n");
            }
            return;
        }
        for (int i=0; i<3; i++) {
            list.add(operator[i]);
            dfs(depth+1, N, list);
            list.remove(list.size()-1);
        }

    }
    public static int calculate(List<String> list) {

        int result = 0;
        int num = 1;
        int sign = 1;

        for (int i=0; i<list.size(); i++) {
            String op = list.get(i);
            int next = i+2;

            if (op.equals(" ")) {
                num = num * 10 + next;
            }
            else {
                result += sign * num;

                num = next;
                sign = op.equals("+") ? 1 : -1;
            }
        }
        return result + sign * num;


    }

}