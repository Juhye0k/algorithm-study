
import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        PriorityQueue<Long> pq = new PriorityQueue<>();
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            pq.add(Long.parseLong(st.nextToken()));
        }

        for (int i = 0; i < m; i++) {
            long num1 = pq.poll();
            long num2 = pq.poll();

            long result = num1 + num2;
            pq.add(result);
            pq.add(result);

        }
        long answer = 0;
        for (int i=0; i<n; i++) {
            answer += pq.poll();
        }
        System.out.println(answer);
    }




}