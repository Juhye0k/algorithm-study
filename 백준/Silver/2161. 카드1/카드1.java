

import org.w3c.dom.Node;

import java.io.*;
import java.util.*;






public class Main {




    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        Queue<Integer> queue = new LinkedList<>();

        StringBuilder sb = new StringBuilder();
        for (int i=1; i<=N; i++) {
            queue.add(i);
        }

        while (queue.size() > 1) {
            int a = queue.poll();
            sb.append(a).append(" ");
            int b = queue.poll();
            queue.add(b);
        }
        sb.append(queue.poll());
        System.out.println(sb);








    }

}