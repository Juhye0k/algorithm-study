import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] people = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            st.nextToken(); // 시작 시간 (사용 안 함)
            st.nextToken(); // 끝나는 시간 (사용 안 함)
            people[i] = Integer.parseInt(st.nextToken());
        }

        // N이 1일 때 예외 처리
        if (N == 1) {
            System.out.println(people[1]);
            return;
        }

        int[] dp = new int[N + 1];
        dp[1] = people[1];
        dp[2] = Math.max(people[1], people[2]);

        for (int i = 3; i <= N; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + people[i]);
        }

        System.out.println(dp[N]);
    }
}