import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[][] map = new int[1001][1001];
        int[] count = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());

            // 색종이 번호 덮어쓰기
            for (int r = y; r < y + h; r++) {
                for (int c = x; c < x + w; c++) {
                    map[r][c] = i;
                }
            }
        }

        // 각 색종이의 보이는 면적 계산
        for (int i = 0; i < 1001; i++) {
            for (int j = 0; j < 1001; j++) {
                count[map[i][j]]++;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= N; i++) {
            sb.append(count[i]).append('\n');
        }

        System.out.print(sb);
    }
}