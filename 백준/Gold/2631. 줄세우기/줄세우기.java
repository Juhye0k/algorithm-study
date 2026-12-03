
import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;


public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));


        int n = Integer.parseInt(br.readLine());
        int[] child = new int[n];

        for (int i=0; i<n; i++) {
            child[i] = Integer.parseInt(br.readLine());
        }

        int[] dp = new int[n];
        int longest = 0;

        for (int i=0; i<n; i++) {
            dp[i] = 1;

            for (int j=0; j<i; j++) {
                if (child[j] < child[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            longest = Math.max(longest, dp[i]);
        }
        System.out.println(n-longest);
    }
}