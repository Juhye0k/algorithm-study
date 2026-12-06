import java.io.*;
import java.util.*;

public class Main {
    static boolean[][] visited;
    static int[] dx = {1,0,-1,0};
    static int[] dy = {0,1,0,-1};
    static int n,m;
    static int[][] ar;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        visited = new boolean[n][m];
        ar = new int[n][m];

        for (int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<m; j++) {
                ar[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int answer = 0;
        int count=0;
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(ar[i][j]==1 && !visited[i][j]) {
                    int result = bfs(new int[]{i,j});
                    count++;
                    if(answer<result) {
                        answer = result;
                    }
                }
            }
        }
        System.out.println(count);
        System.out.println(answer);
    }
    public static int bfs(int[] start) {
        Queue<int[]> q = new ArrayDeque<>();
        int result = 1;
        visited[start[0]][start[1]] = true;
        q.add(start);

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            for (int d=0; d<4; d++) {
                int nx = cur[0] + dx[d];
                int ny = cur[1] + dy[d];
                if(isCan(nx, ny) || ar[nx][ny]==0) continue;
                if(visited[nx][ny]) continue;
                q.add(new int[]{nx,ny});
                visited[nx][ny] = true;
                result++;
            }
        }
        return result;
    }
    public static boolean isCan(int x, int y) {
        return x<0 || x>=n || y<0 || y>=m;
    }
}