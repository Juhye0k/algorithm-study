
import java.io.*;
import java.util.*;



public class Main {
    static int[] dx = {0, -1, -1, 0, 1, 1, 1, 0, -1};
    static int[] dy = {0, 0, 1, 1, 1, 0, -1, -1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        char[][] str = new char[8][8];

        for (int i = 0; i < 8; i++) {
            String s = br.readLine();
            for (int j = 0; j < 8; j++) {
                str[i][j] = s.charAt(j);
            }
        }
        System.out.println(bfs(new int[]{7,0}, str));
    }

    public static int bfs(int[] start, char[][] str) {
        Queue<int[]> q = new ArrayDeque<>();
        q.add(start);
        int time = 0;
        while (!q.isEmpty()) {
            if (time> 8) return 1;

            boolean[][] visited = new boolean[8][8];
            int size = q.size();

            for (int s = 0; s<size; s++) {
                int[] cur = q.poll();
                int x = cur[0];
                int y = cur[1];
                if(str[x][y] == '#') continue;

                if (x==0 && y==7) {
                    return 1;
                }

                for (int d=0; d<9; d++) {
                    int nx = x + dx[d];
                    int ny = y + dy[d];
                    if (nx < 0 || nx >= 8 || ny < 0 || ny >= 8) continue;
                    if (str[nx][ny] == '#' || visited[nx][ny]) continue;

                    visited[nx][ny] = true;
                    q.add(new int[]{nx, ny});
                }
            }
            move(str);
            time++;
        }
        return 0;
    }

    public static void move(char[][] str) {
        for (int i= 6; i>=0; i--) {
            for (int j=0; j<8; j++) {
                str[i+1][j] = str[i][j];
            }
        }
        for (int j=0; j<8; j++) {
            str[0][j] = '.';
        }
    }
}