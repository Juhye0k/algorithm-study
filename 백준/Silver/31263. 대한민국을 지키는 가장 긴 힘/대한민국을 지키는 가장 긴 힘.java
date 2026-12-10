import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int end = 1; end <= n; end++) {
            int value = 0;

            // 마지막 숫자의 길이를 1, 2, 3자리로 시도한다.
            for (int length = 1; length <= 3 && end - length >= 0; length++) {
                int start = end - length;

                // 숫자 앞에 불필요한 0이 붙으면 안 된다.
                if (s.charAt(start) == '0') {
                    continue;
                }

                value = Integer.parseInt(s.substring(start, end));

                if (value >= 1 && value <= 641) {
                    dp[end] = Math.min(dp[end], dp[start] + 1);
                }
            }
        }

        System.out.println(dp[n]);
    }
}