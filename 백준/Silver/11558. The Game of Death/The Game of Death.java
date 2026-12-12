import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();
        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());
            int[] target = new int[N + 1];
            
            for (int i = 1; i <= N; i++) {
                target[i] = Integer.parseInt(br.readLine().trim());
            }

            boolean[] visited = new boolean[N + 1];
            int current = 1; // 희현(1번)부터 시작
            int count = 0;
            boolean found = false;

            while (!visited[current]) {
                if (current == N) { // 주경(N번)에게 도달한 경우
                    found = true;
                    break;
                }
                visited[current] = true;
                current = target[current];
                count++;
            }

            sb.append(found ? count : 0).append("\n");
        }
        System.out.print(sb);
    }
}