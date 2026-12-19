
import java.io.*;
import java.util.*;

class Node {
    int x,y;
    int count;

    public Node (int x, int y, int count) {
        this.x = x;
        this.y = y;
        this.count = count;
    }

}

public class Main {

    static int[] dx = {1,0,-1,0};
    static int[] dy = {0,1,0,-1};
    static int n;
    static int[][] ar;
    static int answer = Integer.MAX_VALUE;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        n = Integer.parseInt(br.readLine());

        ar = new int[n][n];

        for (int i=0; i<n; i++) {
            String str = br.readLine();
            for (int j=0; j<n; j++) {
                ar[i][j] = str.charAt(j) - '0';
            }
        }

        bfs(new Node(0,0,0));
        System.out.println(answer);


    }
    public static void bfs(Node start) {
        Queue<Node> q = new ArrayDeque<>();
        int[][] visited = new int[n][n];
        for (int i=0; i<n; i++) {
            Arrays.fill(visited[i], -1);
        }
        visited[start.x][start.y] = 0;
        q.add(start);

        while (!q.isEmpty()) {
            Node temp = q.poll();

            if (temp.x == n-1 && temp.y == n-1) {
                answer = Math.min(answer, temp.count);
                continue;
            }

            for (int i=0; i<4; i++) {
                int nx = temp.x + dx[i];
                int ny = temp.y + dy[i];
                if(!canMove(nx,ny)) continue;
                int nextCount = (ar[nx][ny] == 0) ? temp.count+1 : temp.count;
                if(visited[nx][ny] != -1 && nextCount >= visited[nx][ny]) continue;

                // 벽인 경우
                visited[nx][ny] = nextCount;
                q.add(new Node(nx,ny,nextCount));
            }
        }
    }


    public static boolean canMove(int x, int y) {
        return x >= 0 && x < n && y >= 0 && y < n;
    }
}