
import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;


public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        StringBuilder sb = new StringBuilder();

        for (int i=0; i<3; i++) {

            int N = Integer.parseInt(br.readLine());

            int[] values = new int[N];
            int[] counts = new int[N];
            int total = 0;

            for (int j=0; j<N; j++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                values[j] = Integer.parseInt(st.nextToken());
                counts[j] = Integer.parseInt(st.nextToken());
                total += values[j] * counts[j];
            }

            if (total%2 == 1) {
                sb.append("0\n");
                continue;
            }

            int target = total/2;

            int[] dp = new int[target+1];
            Arrays.fill(dp, -1);
            dp[0] = 0;

            for (int j=0; j<N; j++) {
                int value = values[j];
                int count = counts[j];

                for (int sum = 0; sum<=target; sum++) {
                    if (dp[sum]>=0) {
                        dp[sum] = count;
                    }
                    else if (sum>= value && dp[sum-value]>=0) {
                        dp[sum] = dp[sum-value] - 1;
                    }
                }
            }
            sb.append(dp[target] >=0 ? 1:0).append("\n");
        }
        System.out.println(sb);
    }
}