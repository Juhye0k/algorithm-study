import java.io.*;
import java.util.*;





public class Main {


    static int[][] ar;
    static int n;
    static int answer;
    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());
        ar = new int[n][n];
        answer = 0;
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                ar[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        long[][] dp = new long[n][n];
        dp[0][0] = 1;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                int jump = ar[i][j];
                if (jump == 0 || dp[i][j] == 0) continue;

                if(i+jump <n) {
                    dp[i+jump][j] += dp[i][j];
                }
                if(j+jump <n) {
                    dp[i][j+jump] += dp[i][j];
                }
            }
        }

        System.out.println(dp[n-1][n-1]);

    }

}