import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int[] T = new int[N + 1];
        int[] P = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            T[i] = Integer.parseInt(st.nextToken());
            P[i] = Integer.parseInt(st.nextToken());
        }

        // dp[N + 1] = 0 (퇴사일 당일 수익은 0)
        int[] dp = new int[N + 2];

        for (int i = N; i >= 1; i--) {
            int endDay = i + T[i];

            if (endDay <= N + 1) {
                // 오늘 상담을 하는 경우 vs 건너뛰는 경우 비교
                dp[i] = Math.max(dp[i + 1], P[i] + dp[endDay]);
            } else {
                // 퇴사일을 초과하면 상담 불가
                dp[i] = dp[i + 1];
            }
        }

        System.out.println(dp[1]);
    }
}