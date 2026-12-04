import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;


class Node {
    int x, y;
    int num;

    public Node(int x, int y, int num) {
        this.x = x;
        this.y = y;
        this.num = num;
    }
}

public class Main {

    static int answer  = Integer.MAX_VALUE;
    static List<Node> list;
    static boolean[][] visited;

    static int[][][] directions = {
            {},
            {{0},{1},{2},{3}},
            {{0,2},{1,3}},
            {{0,1},{1,2},{2,3},{3,0}},
            {{0,1,2},{1,2,3},{2,3,0},{3,0,1}},
            {{0,1,2,3}}
    };
    static int[] dx = {1, 0, -1, 0};
    static int[] dy = {0, 1, 0, -1};

    static int N;
    static int M;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        int[][] ar = new int[N][M];
        list = new ArrayList<>();
        visited = new boolean[N][M];

        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<M; j++) {
                ar[i][j] = Integer.parseInt(st.nextToken());
                if (ar[i][j]>=1 && ar[i][j] <=5) list.add(new Node(i, j, ar[i][j]));
            }
        }

        dfs(0,ar);
        System.out.println(answer);
        /*
        1번~ 5번 CCTV의 방향이 주어짐

        1. dfs를 통해 1~5까지의 숫자를 순회한다.
        2. 해당 숫자가 볼 수 있는 영역을 바탕으로, 어느 방향을 볼지 정한다.
        3. 모두 지정이 되었으면, 그때의 최소 사각지대, 즉 0의 크기를 구한다

         */
    }
    public static void dfs(int depth, int[][] ar) {

        // 전부 방문했을 때
        if (depth == list.size()) {
            int blind = 0;
            for (int[] row : ar) {
                for (int cell : row) {
                    if (cell == 0) blind++;
                }
            }
            answer = Math.min(answer,blind);
            return;
        }
        Node camera = list.get(depth);

        for (int[] option : directions[camera.num]) {
            // 이전 방문이 다음 방문에 영향이 가지 않게 배열을 복사
            int[][] next = new int[N][];
            for (int i=0; i<N; i++) {
                next[i] = ar[i].clone();
            }

            // 해당 방향으로 갔을 때 가능한 옵션들
            for (int dir : option) {
                mark(next, camera.x, camera.y, dir);
            }
            dfs(depth+1, next);
        }

    }

    static void mark(int[][] ar, int x, int y, int dir) {
        int nx = x+dx[dir];
        int ny = y+dy[dir];

        while (nx>=0 && nx<N && ny>=0 && ny<M) {
            if (ar[nx][ny] == 0) {
                ar[nx][ny] = -1;
            }
            if (ar[nx][ny] == 6) break;
            nx += dx[dir];
            ny += dy[dir];
        }
    }
}