

import org.w3c.dom.Node;

import java.io.*;
import java.util.*;






public class Main {




    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] ar = new int[N];
        for (int i=0; i<N; i++) {
            ar[i] = Integer.parseInt(st.nextToken());
        }
        int[] dp = new int[N];
        Arrays.fill(dp,1);

        int maxLen = 1;
        for (int i=1; i<N; i++) {
            for (int j=0; j<i; j++) {
                if (ar[j] > ar[i]) {
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        System.out.println(N-maxLen);








    }

}