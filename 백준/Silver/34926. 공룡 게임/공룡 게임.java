import java.io.*;
import java.util.*;



public class Main {


    static boolean[] visited;
    static boolean answer;
    static int K;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 맵의 길이
        int N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        String s = br.readLine();
        String[] list = new String[N+1];
        for (int i = 0; i < N; i++) {
            list[i+1] = s.substring(i, i+1);
        }

        int[] dp = new int[N+1];
        dp[1] = 1;
        for (int i = 1; i <= N; i++) {
            if(dp[i]==0) continue;
            if(i+1<=N && !list[i+1].equals("#")) {
                dp[i+1] = dp[i] + 1;
            }
            if(i+K<=N && !list[i+K].equals("#")) {
                dp[i+K] = dp[i] + 1;
            }
        }

        System.out.println(dp[N]!=-0 ? "YES" : "NO");

    }


}