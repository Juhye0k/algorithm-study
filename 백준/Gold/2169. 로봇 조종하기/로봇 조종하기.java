import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] dp = new int[M];
        int[] row = new int[M];
        int[] fromLeft = new int[M];
        int[] fromRight = new int[M];

        // 첫 행에서는 시작점부터 오른쪽으로 이동한다.
        st = new StringTokenizer(br.readLine());
        dp[0] = Integer.parseInt(st.nextToken());

        for (int c = 1; c < M; c++) {
            dp[c] = dp[c - 1] + Integer.parseInt(st.nextToken());
        }

        for (int r = 1; r < N; r++) {
            st = new StringTokenizer(br.readLine());

            for (int c = 0; c < M; c++) {
                row[c] = Integer.parseInt(st.nextToken());
            }

            // 위에서 내려오거나 왼쪽 칸에서 이동한다.
            fromLeft[0] = dp[0] + row[0];
            for (int c = 1; c < M; c++) {
                fromLeft[c] = Math.max(dp[c], fromLeft[c - 1]) + row[c];
            }

            // 위에서 내려오거나 오른쪽 칸에서 이동한다.
            fromRight[M - 1] = dp[M - 1] + row[M - 1];
            for (int c = M - 2; c >= 0; c--) {
                fromRight[c] = Math.max(dp[c], fromRight[c + 1]) + row[c];
            }

            // 양쪽 탐색을 마친 뒤 현재 행의 결과를 저장한다.
            for (int c = 0; c < M; c++) {
                dp[c] = Math.max(fromLeft[c], fromRight[c]);
            }
        }

        System.out.println(dp[M - 1]);
    }
}